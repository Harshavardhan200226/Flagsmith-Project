package com.normal.controller;

import java.util.List;

import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
@RequestMapping("/api/notes")
@CrossOrigin(origins = "*")
public class NotesController {

    private static final String API_KEY = "your-api-key-here";
    private static final String AI_ENDPOINT = "https://api.openai.com/v1/chat/completions";

    // 1. Controller DTOs
    public static class NoteRequest {
        private String text;
        public String getText() { return text; }
        public void setText(String text) { this.text = text; }
    }

    public static class NoteResponse {
        private String summary;
        public NoteResponse(String summary) { this.summary = summary; }
        public String getSummary() { return summary; }
        public void setSummary(String summary) { this.summary = summary; }
    }

    // 2. OpenAI Payload Classes (No messy maps or angle brackets needed here!)
    public static class OpenAiRequest {
        private String model = "gpt-3.5-turbo";
        private List<Message> messages;

        public OpenAiRequest(List<Message> messages) {
            this.messages = messages;
        }

        public String getModel() { return model; }
        public List<Message> getMessages() { return messages; }
    }

    public static class Message {
        private String role;
        private String content;

        public Message(String role, String content) {
            this.role = role;
            this.content = content;
        }

        public String getRole() { return role; }
        public String getContent() { return content; }
    }

    // OpenAI Response Mapping Classes
    public static class OpenAiResponse {
        private List<Choice> choices;
        public List<Choice> getChoices() { return choices; }
        public void setChoices(List<Choice> choices) { this.choices = choices; }
    }

    public static class Choice {
        private ResponseMessage message;
        public ResponseMessage getMessage() { return message; }
        public void setMessage(ResponseMessage message) { this.message = message; }
    }

    public static class ResponseMessage {
        private String content;
        public String getContent() { return content; }
        public void setContent(String content) { this.content = content; }
    }

    @PostMapping("/summarize")
    public ResponseEntity<NoteResponse> summarizeNotes(@RequestBody NoteRequest request) {
        String userNotes = (request != null && request.getText() != null) ? request.getText() : "";

        if (userNotes.trim().isEmpty()) {
            return ResponseEntity.badRequest().body(new NoteResponse("Error: Notes text cannot be empty."));
        }

        try {
            String aiSummary = callAI(userNotes);
            return ResponseEntity.ok(new NoteResponse(aiSummary));

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new NoteResponse("Error communicating with AI: " + e.getMessage()));
        }
    }

    private String callAI(String promptText) {
        RestTemplate restTemplate = new RestTemplate();
        
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setBearerAuth(API_KEY);

        // Clean object-based payload
        List<Message> messages = List.of(
            new Message("system", "You are a helpful assistant that summarizes and formats messy notes into clean markdown bulletins."),
            new Message("user", promptText)
        );

        OpenAiRequest payload = new OpenAiRequest(messages);
        HttpEntity<OpenAiRequest> entity = new HttpEntity<>(payload, headers);
        
        try {
            // Spring automatically maps the JSON response into our OpenAiResponse object
            ResponseEntity<OpenAiResponse> response = restTemplate.exchange(
                AI_ENDPOINT,
                HttpMethod.POST,
                entity,
                OpenAiResponse.class
            );
            
            if (response.getStatusCode().is2xxSuccessful() && response.getBody() != null) {
                OpenAiResponse body = response.getBody();
                if (body.getChoices() != null && !body.getChoices().isEmpty()) {
                    ResponseMessage msg = body.getChoices().get(0).getMessage();
                    if (msg != null && msg.getContent() != null) {
                        return msg.getContent();
                    }
                }
            }
        } catch (Exception e) {
            return "Error parsing AI response: " + e.getMessage();
        }
        
        return "Could not parse AI response.";
    }
}