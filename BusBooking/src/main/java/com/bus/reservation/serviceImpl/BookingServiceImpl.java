package com.bus.reservation.serviceImpl;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bus.reservation.entity.Booking;
import com.bus.reservation.entity.Bus;
import com.bus.reservation.entity.Passenger;
import com.bus.reservation.entity.User;
import com.bus.reservation.model.BookingRequestDTO;
import com.bus.reservation.model.PassengerDTO;
import com.bus.reservation.model.UserDetails;
import com.bus.reservation.repository.BookingRepository;
import com.bus.reservation.repository.BusRepository;
import com.bus.reservation.repository.PassengerRepository;
import com.bus.reservation.repository.UserRepository;
import com.bus.reservation.serviceInterface.IBookingService;

import jakarta.transaction.Transactional;

@Service
public class BookingServiceImpl implements IBookingService {

    @Autowired private BookingRepository bookingRepo;
    @Autowired private UserRepository userRepo;
    @Autowired private BusRepository busRepo;
    @Autowired private PassengerRepository passengerRepo;
    //@Autowired private EmailService emailService; // Assume implemented for SMTP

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

        for (PassengerDTO pDto : dto.getPassengers()) {
            Passenger passenger = new Passenger();
            passenger.setName(pDto.getName());
            passenger.setAge(pDto.getAge());
            passenger.setGender(pDto.getGender());
            passenger.setBooking(savedBooking); // Link to the saved booking
            
            passengerRepo.save(passenger);
        }

        return savedBooking;
    }
    @Override
    public void updatePassword(Long userId, String newPassword) {
        User user = userRepo.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
                
        user.setPassword(newPassword); 
        userRepo.save(user); 
    }

    @Override
    public List<Booking> getAllBookingsForAdmin() {
        return bookingRepo.findAll(); 
    }
    
    @Override
    public List<Booking> getBookingHistory(String username) {
        return bookingRepo.findByUserUsername(username);
    }
	@Override
	public int loginUser(UserDetails dto) {
		User user=new User();
		user.setUsername(dto.getUserName());
		user.setPassword(dto.getPassword());
		userRepo.save(user);
		return 0;
	}
}
