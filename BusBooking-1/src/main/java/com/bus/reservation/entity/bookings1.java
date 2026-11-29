package com.bus.reservation.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name="bookings1")
@Data
public class bookings1 {
	private Long id;
	@ManyToOne
	@JoinColumn(name="users1_id")
	private users1 user;
	@ManyToOne
	@JoinColumn(name="buses1_id")
	private Bus bus;
	private LocalDate travelDate;
    private LocalDateTime bookingDateTime;
    private String seatNumbers;
    private String status;

}
