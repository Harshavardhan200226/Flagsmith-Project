package com.busticketbooking.Repository;

import com.bus.reservation.entity.Bus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface BusRepository extends JpaRepository<Bus, Long> {
    
    // Custom query to find buses based on route
    List<Bus> findBySourceAndDestination(String source, String destination);
    
    // Find a bus by its unique registration number
    Bus findByBusNumber(String busNumber);
}
