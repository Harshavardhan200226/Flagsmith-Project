package com.busticketbooking.Repository;

import com.bus.reservation.entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {
    
    // Find all bookings for a specific passenger by email
    List<Booking> findByPassengerEmail(String email);
    
    // Find bookings by status (e.g., "CONFIRMED" or "PENDING")
    List<Booking> findByStatus(String status);
}
