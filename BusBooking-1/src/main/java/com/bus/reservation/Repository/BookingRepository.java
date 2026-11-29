package com.bus.reservation.Repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bus.reservation.entity.bookings1;

public interface BookingRepository extends JpaRepository<bookings1,Long>{
	List<bookings1> findByUserName(String username);
	List<bookings1> findByStatus(String status);
	List<bookings1> findByTravelDateAndTime(LocalDate start, LocalDate end);

}
