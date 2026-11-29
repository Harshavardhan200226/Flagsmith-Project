package com.bus.reservation.Service;

import java.security.Principal;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bus.reservation.DTO.PassengerDTO;
import com.bus.reservation.DTO.UserDetailsDTO;
import com.bus.reservation.DTO.bookingRequestDTO;
import com.bus.reservation.Repository.BookingRepository;
import com.bus.reservation.Repository.UserRepository;
import com.bus.reservation.Repository.busRepository;
import com.bus.reservation.entity.Booking;
import com.bus.reservation.entity.Bus;
import com.bus.reservation.entity.Passenger;
import com.bus.reservation.entity.User;

@Service
public class BookingServiceImpl implements BookingService{
	@Autowired BookingRepository bookRepo;
	@Autowired busRepository busRepo;
	@Autowired UserRepository userRepo;
	@Override
	public void updatePassword(String newPassword, long userId) {
		User user=userRepo.findById(userId).orElseThrow(() -> new RuntimeException("User is not found"));
		user.setPassword(newPassword);
		userRepo.save(user);
		
	}
	@Override
	public List<Booking> getAllHistory() {
		return bookRepo.findAll();
	}
	@Override
	@Autowired private PassengerRepository passengerRepo;

	@Override
	@Transactional
	public Booking confirmBooking(BookingRequestDTO dto, String username) {
	    // 1. Validate User and Bus
	    User user = userRepo.findByUsername(username)
	            .orElseThrow(() -> new RuntimeException("User not found"));
	    
	    Bus bus = busRepo.findById(dto.getBusId())
	            .orElseThrow(() -> new RuntimeException("Bus not found with ID: " + dto.getBusId()));

	    // 2. Generate Seat Numbers (e.g., S1, S2 based on passenger count)
	    int count = dto.getPassengers().size();
	    StringBuilder seats = new StringBuilder();
	    for (int i = 1; i <= count; i++) {
	        seats.append("S").append(i);
	        if (i < count) seats.append(", ");
	    }

	    // 3. Create and Save Booking
	    Booking booking = new Booking();
	    booking.setUser(user);
	    booking.setBus(bus);
	    booking.setTravelDate(dto.getTravelDate());
	    booking.setBookingDateTime(LocalDateTime.now());
	    booking.setSeatNumbers(seats.toString()); // Dynamic seats added here
	    booking.setStatus("CONFIRMED");

	    Booking savedBooking = bookingRepo.save(booking);

	    // 4. Create and Save Passengers from DTO
	    for (PassengerDTO pDto : dto.getPassengers()) {
	        Passenger passenger = new Passenger();
	        passenger.setName(pDto.getName());
	        passenger.setAge(pDto.getAge());
	        passenger.setGender(pDto.getGender());
	        passenger.setBooking(savedBooking); // Link to the saved booking
	        
	        Passenger.save(passenger);
	    }

	    return savedBooking;
	}
	}
	@Override
	public String loginUser(UserDetailsDTO dto) {
		// TODO Auto-generated method stub
		return null;
	}
	@Override
	public List<Booking> getMyHistory(Principal principal) {
		// TODO Auto-generated method stub
		return null;
	}
}
