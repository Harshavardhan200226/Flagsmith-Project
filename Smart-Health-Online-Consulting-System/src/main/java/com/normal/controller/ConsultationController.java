package com.normal.controller;

import com.normal.entity.*;
import com.normal.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/consultations")
@CrossOrigin(origins = "*")
public class ConsultationController {

    @Autowired private AppointmentRepository appointmentRepo;
    @Autowired private HealthQueryRepository queryRepo;

    private static final List<String> ALL_SLOTS = List.of(
        "09:00 AM", "10:00 AM", "11:00 AM", "12:00 PM",
        "02:00 PM", "03:00 PM", "04:00 PM", "05:00 PM"
    );

    @GetMapping("/available-slots")
    public List<String> getAvailableSlots(
            @RequestParam Long doctorId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {

        Set<String> booked = appointmentRepo
            .findByDoctorIdAndAppointmentDateAndStatusNot(doctorId, date, AppointmentStatus.CANCELLED)
            .stream()
            .map(Appointment::getTimeSlot)
            .collect(Collectors.toSet());

        return ALL_SLOTS.stream().filter(s -> !booked.contains(s)).toList();
    }

    @PostMapping("/book")
    public ResponseEntity<?> bookAppointment(@RequestBody Appointment appt) {
        try {
            appt.setStatus(AppointmentStatus.PENDING);
            return ResponseEntity.ok(appointmentRepo.save(appt));
        } catch (DataIntegrityViolationException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                .body("This time slot was just booked by another patient. Please pick another slot.");
        }
    }

    @GetMapping("/patient/{patientId}")
    public List<Appointment> getPatientAppointments(@PathVariable Long patientId) {
        return appointmentRepo.findByPatientId(patientId);
    }

    @GetMapping("/doctor/{doctorId}")
    public List<Appointment> getDoctorAppointments(@PathVariable Long doctorId) {
        return appointmentRepo.findByDoctorId(doctorId);
    }

    @PutMapping("/{id}/cancel")
    public ResponseEntity<?> cancelAppointment(@PathVariable Long id) {
        Appointment appt = appointmentRepo.findById(id).orElseThrow();
        appt.setStatus(AppointmentStatus.CANCELLED);
        appointmentRepo.save(appt);
        return ResponseEntity.ok("Cancelled and slot released.");
    }

}
