package com.normal.Service;

import com.normal.dto.BookingRequest;
import com.normal.model.Booking;

import java.util.List;

public interface IBookingService {
    Booking confirmBooking(BookingRequest dto, String username);
    List<Booking> getBookingHistory(String username);
    List<Booking> getAllBookingsForAdmin();
    void updatePassword(String username, String newPassword);
}
