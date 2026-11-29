package com.busticketbooking.entity;
import jakarta.persistence.*;
import lombok.Data;

@Entity @Data
public class Bus {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String busNumber;
    private String source;
    private String destination;
    private Double fare;
}
