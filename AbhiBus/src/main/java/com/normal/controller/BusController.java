package com.normal.controller;
import java.security.Principal;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.normal.Service.IBookingService;
import com.normal.dto.BookingRequest;
import com.normal.model.Booking;

@RestController
@RequestMapping("/api/v1/bus")
public class BusController {

    @Autowired private IBookingService bookingService;

    // 1. Update Password
    @PutMapping("/user/password")
    public ResponseEntity<String> updatePassword(@RequestParam String newPassword, Principal principal) {
        bookingService.updatePassword(principal.getName(), newPassword);
        return ResponseEntity.ok("Password updated successfully");
    }

    // 2. HR/Admin: Check all bookings (Requirement #3)
    @GetMapping("/admin/history")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<Booking>> getAllHistory() {
        return ResponseEntity.ok(bookingService.getAllBookingsForAdmin());
    }

    // 3. User: Book Seat (Requirement #4 & #5)
    @PostMapping("/book")
    public ResponseEntity<Booking> bookSeat(@RequestBody BookingRequest dto, Principal principal) {
        return ResponseEntity.ok(bookingService.confirmBooking(dto, principal.getName()));
    }
    
    // 4. User: Personal History
    @GetMapping("/my-bookings")
    public ResponseEntity<List<Booking>> getMyHistory(Principal principal) {
        return ResponseEntity.ok(bookingService.getBookingHistory(principal.getName()));
    }
}