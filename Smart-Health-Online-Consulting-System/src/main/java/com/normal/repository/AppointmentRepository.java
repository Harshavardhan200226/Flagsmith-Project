package com.normal.repository;

import com.normal.entity.*;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.util.List;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
 List<Appointment> findByDoctorIdAndAppointmentDateAndStatusNot(Long doctorId, LocalDate date, AppointmentStatus status);
 List<Appointment> findByPatientId(Long patientId);
 List<Appointment> findByDoctorId(Long doctorId);
}