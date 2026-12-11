package com.normal.service;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

@Service
public class AiService {

    @Value("${gemini.api.key}")
    private String apiKey;

    @Value("${gemini.api.url}")
    private String apiUrl;

    private final RestClient restClient = RestClient.create();

    private String retrieveClinicalProtocol(String symptoms) {
        String lower = symptoms.toLowerCase();
        if (lower.contains("chest") || lower.contains("breath")) {
            return "CARDIAC_SOP: Rule out acute coronary syndrome. Recommend ECG, Troponin-I, and Senior Cardiologist consult.";
        } else if (lower.contains("fever") || lower.contains("cough")) {
            return "RESPIRATORY_SOP: Check SpO2 and hydration. If fever > 3 days, order CBC and CRP. Consult General Medicine.";
        } else if (lower.contains("headache") || lower.contains("dizzy")) {
            return "NEURO_SOP: Screen for red-flag neurological deficits and BP spikes. Consult Neurology.";
        }
        return "GENERAL_TRIAGE_SOP: Document symptom onset, severity (1-10), and current medications for specialist review.";
    }

    @SuppressWarnings("unchecked")
    public String generateTriageReport(String symptoms) {
        String protocol = retrieveClinicalProtocol(symptoms);
        String prompt = """
            You are the MedBridge AI Clinical Triage Assistant.
            Hospital RAG Protocol: %s
            Patient Symptoms: %s

            Provide a structured preliminary triage note with:
            1. Urgency Level (LOW / MODERATE / HIGH)
            2. Recommended Specialist Department
            3. Suggested Diagnostic Questions & Lab Tests
            4. Brief Disclaimer (Requires licensed doctor confirmation).
            """.formatted(protocol, symptoms);

        if (apiKey == null || apiKey.startsWith("YOUR_")) {
            return "AI Triage (Offline Demo Mode - Add Gemini API Key in application.properties):\n"
                 + "Matched Protocol: " + protocol + "\n"
                 + "Action: Please book an appointment with the recommended specialist above.";
        }

        Map<String, Object> body = Map.of(
            "contents", List.of(Map.of("parts", List.of(Map.of("text", prompt))))
        );

//        Map<String, Object> response = restClient.post()
//                .uri(apiUrl + "?key=" + apiKey)
//                .contentType(MediaType.APPLICATION_JSON)
//                .body(body)
//                .retrieve()
//                .body(Map.class);
//
//        List> candidates = (List>) response.get("candidates");
//        Map<String, Object> content = (Map<String, Object>) candidates.get(0).get("content");
//        List> parts = (List>) content.get("parts");
//        return (String) parts.get(0).get("text");
        String jsonResponse = restClient.post()
                .uri(apiUrl + "?key=" + apiKey)
                .contentType(MediaType.APPLICATION_JSON)
                .body(body)
                .retrieve()
                .body(String.class);

        try {
            JsonNode root = new ObjectMapper().readTree(jsonResponse);
            return root.path("candidates").get(0)
                       .path("content").path("parts").get(0)
                       .path("text").asText();
        } catch (Exception e) {
            return "Unable to parse AI response: " + e.getMessage();
        }
    }
}
