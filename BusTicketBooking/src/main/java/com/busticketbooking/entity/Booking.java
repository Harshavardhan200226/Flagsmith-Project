package com.busticketbooking.entity;
import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Entity @Data
public class Booking {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long busId;
    private String passengerName;
    private String passengerEmail;
    private String status; 
    private LocalDate journeyDate;
}