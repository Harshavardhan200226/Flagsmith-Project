package com.bus.reservation.Service;

import java.security.Principal;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import com.bus.reservation.DTO.UserDetailsDTO;
import com.bus.reservation.DTO.bookingRequestDTO;
import com.bus.reservation.entity.Booking;

public interface BookingService {
	public void updatePassword(String newPassword, long userId);
	public List<Booking> getAllHistory();
	public Booking confirmBooking(bookingRequestDTO dto, String username);
	public String loginUser(UserDetailsDTO dto);
	public List<Booking> getMyHistory(Principal principal);
	
}
