package com.normal.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.normal.entity.MedicalReport;

public interface MedicalReportRepository extends JpaRepository<MedicalReport, Long> {
	List<MedicalReport> findByPatientId(Long patientId);

	MedicalReport save(MedicalReport report);
}
