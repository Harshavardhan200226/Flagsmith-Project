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

import com.bus.reservation.DTO.UserDetailsDTO;
import com.bus.reservation.DTO.bookingRequestDTO;
import com.bus.reservation.Service.BookingService;
import com.bus.reservation.entity.Booking;

@RestController
@RequestMapping("/api/bus")
public class BookingController {
	@Autowired BookingService bookingService;
	@PutMapping("/user/password")
	public ResponseEntity<String> updatePassword(@RequestParam String newPassword, @RequestParam long userId){
	bookingService.updatePassword(newPassword, userId);
	return ResponseEntity.ok("Password updated successfully");
	}
	@GetMapping("/admin/history")
	public ResponseEntity<List<Booking>> getAllHistory(){
		return ResponseEntity.ok(bookingService.getAllHistory());
	}
	@PostMapping("/book")
	public ResponseEntity<?>bookSeat(@RequestBody bookingRequestDTO dto, Principal principal){
		if(principal==null) {
			return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("User must be logged in to book a seat");
		}
		return ResponseEntity.ok(bookingService.confirmBooking(dto, principal.getName());
	}
	@PostMapping("/login")
	public ResponseEntity<String>login(@RequestBody UserDetailsDTO dto){
		int res=bookingService.loginUser(dto);
		String response="";
		if(res==0) {
			response="Successfully user created";
		}else {
		response="Failed to create user";
		}
	return ResponseEntity.ok(response);	
	}
	@GetMapping("/my-bookings")
	public ResponseEntity<List<Booking>> getMyHistory(Principal principal){
		return ResponseEntity.ok(bookingService.getBookingHistory("harsha@gmail.com"));
	}
}
