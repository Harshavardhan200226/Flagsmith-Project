package com.normal.repository;

import com.normal.entity.*;
import com.normal.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/reports")
@CrossOrigin(origins = "*")
public class ReportController {

 @Autowired private MedicalReportRepository reportRepo;
 @Autowired private AppointmentRepository appointmentRepo;

 @PostMapping("/generate")
 public MedicalReport generateReport(@RequestBody MedicalReport report) {
     MedicalReport saved = reportRepo.save(report);
     if (report.getAppointmentId() != null) {
         appointmentRepo.findById(report.getAppointmentId()).ifPresent(a -> {
             a.setStatus(AppointmentStatus.COMPLETED);
             appointmentRepo.save(a);
         });
     }
     return saved;
 }

 @GetMapping("/patient/{patientId}")
 public List<MedicalReport> getReports(@PathVariable Long patientId) {
     return reportRepo.findByPatientId(patientId);
 }
}
