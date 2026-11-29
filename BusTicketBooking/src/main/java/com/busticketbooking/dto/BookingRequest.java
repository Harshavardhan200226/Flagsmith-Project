package com.busticketbooking.dto;
import lombok.Data;
import java.time.LocalDate;

@Data
public class BookingRequest {
    private Long busId;
    private String passengerName;
    private String passengerEmail;
    private LocalDate journeyDate;
}
