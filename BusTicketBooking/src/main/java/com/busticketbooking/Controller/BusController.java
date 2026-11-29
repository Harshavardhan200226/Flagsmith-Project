package com.bus.reservation.controller;

import com.bus.reservation.entity.Booking;
import com.bus.reservation.service.BusService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/bus")
public class BusController {

    @Autowired
    private BusService busService;

    // 1. Search for available buses
    @GetMapping("/search")
    public ResponseEntity<?> searchBuses(@RequestParam String from, @RequestParam String to) {
        // Logic to return list of buses from DB
        return ResponseEntity.ok("Searching buses from " + from + " to " + to);
    }

    // 2. Book a ticket (Requires JWT)
    @PostMapping("/book")
    public ResponseEntity<Booking> bookTicket(@RequestBody BookingRequest request) {
        Booking savedBooking = busService.createBooking(request);
        return ResponseEntity.ok(savedBooking);
    }
}