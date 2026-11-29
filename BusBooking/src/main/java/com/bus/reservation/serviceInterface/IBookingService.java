package com.bus.reservation.serviceInterface;

import java.util.List;

import org.jspecify.annotations.Nullable;

import com.bus.reservation.entity.Booking;
import com.bus.reservation.model.BookingRequestDTO;
import com.bus.reservation.model.UserDetails;

public interface IBookingService {
    Booking confirmBooking(BookingRequestDTO dto, String username);
    List<Booking> getBookingHistory(String username);
    List<Booking> getAllBookingsForAdmin();
    void updatePassword(Long userId, String newPassword);
	int loginUser(UserDetails dto);
}
