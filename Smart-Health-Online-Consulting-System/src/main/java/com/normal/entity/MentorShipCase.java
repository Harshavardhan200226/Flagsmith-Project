package com.normal.entity;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "mentorship_cases")
public class MentorShipCase {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long juniorDoctorId;
    private Long seniorConsultantId;
    private String caseTitle;
    @Column(columnDefinition = "TEXT")
    private String patientHistorySummary;
    @Column(columnDefinition = "TEXT")
    private String consultantAdvice;
    private String status = "OPEN";
    private LocalDateTime createdAt = LocalDateTime.now();

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getJuniorDoctorId() { return juniorDoctorId; }
    public void setJuniorDoctorId(Long juniorDoctorId) { this.juniorDoctorId = juniorDoctorId; }
    public Long getSeniorConsultantId() { return seniorConsultantId; }
    public void setSeniorConsultantId(Long seniorConsultantId) { this.seniorConsultantId = seniorConsultantId; }
    public String getCaseTitle() { return caseTitle; }
    public void setCaseTitle(String caseTitle) { this.caseTitle = caseTitle; }
    public String getPatientHistorySummary() { return patientHistorySummary; }
    public void setPatientHistorySummary(String patientHistorySummary) { this.patientHistorySummary = patientHistorySummary; }
    public String getConsultantAdvice() { return consultantAdvice; }
    public void setConsultantAdvice(String consultantAdvice) { this.consultantAdvice = consultantAdvice; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}