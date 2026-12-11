package com.normal.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.normal.entity.MedicalReport;
import com.normal.repository.MedicalReportRepository;
import com.normal.service.AiService;

@RestController
@RequestMapping("/api/ai")
@CrossOrigin(origins = "*")
public class AiAssistantController {

 @Autowired private AiService aiService;
 @Autowired private MedicalReportRepository reportRepo;

 @PostMapping("/triage")
 public Map<String, String> triage(@RequestBody Map<String, Object> payload) {
     Long patientId = Long.valueOf(payload.get("patientId").toString());
     String symptoms = payload.get("symptoms").toString();

     String aiSummary = aiService.generateTriageReport(symptoms);

     MedicalReport report = new MedicalReport();
     report.setPatientId(patientId);
     report.setDiagnosis("AI Preliminary Triage Summary");
     report.setPrescription("Pending Licensed Doctor Confirmation");
     report.setDoctorNotes(aiSummary);
     reportRepo.save(report);

     return Map.of("report", aiSummary);
 }
}
