package com.bus.reservation.controller;

import java.security.Principal;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.bus.reservation.entity.Booking;
import com.bus.reservation.model.BookingRequestDTO;
import com.bus.reservation.model.UserDetails;
import com.bus.reservation.serviceInterface.IBookingService;

@RestController
@RequestMapping("/api/v1/bus")
public class BusReservationController {

    @Autowired private IBookingService bookingService;
    @PutMapping("/user/password")
    public ResponseEntity<String> updatePassword(@RequestParam String newPassword,@RequestParam Long userId) {
        bookingService.updatePassword(userId, newPassword);
        return ResponseEntity.ok("Password updated successfully");
    }

    @GetMapping("/admin/history")
    public ResponseEntity<List<Booking>> getAllHistory() {
        return ResponseEntity.ok(bookingService.getAllBookingsForAdmin());
    }

    @PostMapping("/book")
    public ResponseEntity<?> bookSeat(@RequestBody BookingRequestDTO dto, Principal principal) {
        if (principal == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("User must be logged in to book a seat.");
        }
        return ResponseEntity.ok(bookingService.confirmBooking(dto, principal.getName()));
    }
    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody UserDetails dto) {
    	int res=bookingService.loginUser(dto);
    	String response="";
    	if(res==0)
    	{
    		response="Successfully user created";
    	}
    	else
    	{
    		response="failed to create user";
    	}
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/my-bookings")
    public ResponseEntity<List<Booking>> getMyHistory(Principal principal) {
        return ResponseEntity.ok(bookingService.getBookingHistory("santhosh@example.com"));
    }
}
