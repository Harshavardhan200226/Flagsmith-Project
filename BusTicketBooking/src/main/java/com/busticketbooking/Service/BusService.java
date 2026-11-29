package com.busticketbooking.Service;
import com.bus.reservation.entity.Booking;
import com.bus.reservation.repository.BookingRepository;
import com.busticketbooking.Repository.BusRepository;
import com.bus.reservation.dto.BookingRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BusService {
    @Autowired private BusRepository bookingRepo;
    @Autowired private EmailService emailService;

    public Booking createBooking(BookingRequest req) {
        Booking booking = new Booking();
        booking.setBusId(req.getBusId());
        booking.setPassengerName(req.getPassengerName());
        booking.setPassengerEmail(req.getPassengerEmail());
        booking.setStatus("PENDING");
        
        Booking saved = bookingRepo.save(booking);
        emailService.sendBookingEmail(req.getPassengerEmail(), req.getPassengerName(), "PENDING");
        return saved;
    }
}
