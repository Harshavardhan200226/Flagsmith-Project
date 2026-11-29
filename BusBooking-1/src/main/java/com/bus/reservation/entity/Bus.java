package com.bus.reservation.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name="buses1")
@Data
public class Bus {
     private Long id;
     private int bus_id;
     private int total_seats;
     private int source;
     private int destination; 
}
