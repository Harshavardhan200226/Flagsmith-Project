package com.normal.Service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.normal.Repository.BookingRepository;
import com.normal.Repository.BusRepository;
import com.normal.Repository.PassengerRepository;
import com.normal.Repository.UserRepository;
import com.normal.dto.BookingRequest;
import com.normal.dto.PassengerDTO;
import com.normal.model.Booking;
import com.normal.model.Bus;
import com.normal.model.Passenger;
import com.normal.model.User;

@Service
public class BookingServiceImpl implements IBookingService {

    private final BusRepository busRepository;
    private final BookingRepository bookingRepository;
    private final UserRepository userRepository;
    private final PassengerRepository passengerRepository; // Properly injected via constructor
    private final PasswordEncoder passwordEncoder;

    public BookingServiceImpl(BusRepository busRepository,
                              BookingRepository bookingRepository,
                              UserRepository userRepository,
                              PassengerRepository passengerRepository,
                              PasswordEncoder passwordEncoder) {
        this.busRepository = busRepository;
        this.bookingRepository = bookingRepository;
        this.userRepository = userRepository;
        this.passengerRepository = passengerRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    @Transactional
    public Booking confirmBooking(BookingRequest dto, String username) {
        // 1. Validate User and Bus (Using instance variables instead of static calls)
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        Bus bus = busRepository.findById(dto.getBusId())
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
        booking.setBookingTime(LocalDateTime.now());
        booking.setSeatNumbers(dto.getSeatNumbers()); 
        booking.setStatus("CONFIRMED");

        Booking savedBooking = bookingRepository.save(booking);

        // 4. Create and Save Passengers from DTO (Using instance variable)
        for (PassengerDTO pDto : dto.getPassengers()) {
            Passenger passenger = new Passenger();
            passenger.setName(pDto.getName());
            passenger.setAge(pDto.getAge());
            passenger.setGender(pDto.getGender());
            passenger.setBooking(savedBooking); // Link to the saved booking
            
            passengerRepository.save(passenger);
        }

        return savedBooking;
    }

    @Override
    public List<Booking> getBookingHistory(String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found: " + username));
        return bookingRepository.findByUserId(user.getId());
    }

    @Override
    public List<Booking> getAllBookingsForAdmin() {
        return bookingRepository.findAll();
    }

    @Override
    @Transactional
    public void updatePassword(String username, String newPassword) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found: " + username));
        user.setPassword(passwordEncoder.encode(newPassword));
        userRepository.save(user);
    }
}
