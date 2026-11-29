package com.bus.reservation.Repository;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bus.reservation.entity.Bus;

public interface BusRepository {
 List<Bus> findBySourceAndDestination(String source , String destination);
 List<Bus> findBySourceAndDestinationAndDepartureTime(String source, String destination, LocalDateTime startOfDay, LocalDateTime endOfDay);
}
