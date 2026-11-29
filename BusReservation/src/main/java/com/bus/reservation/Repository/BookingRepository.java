package com.bus.reservation.Repository;

import java.util.List;

import com.bus.reservation.entity.Booking;

public interface BookingRepository {

	List<Booking> findAll();

}
