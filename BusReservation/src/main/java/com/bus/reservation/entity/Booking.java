package com.bus.reservation.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.criteria.Fetch;

@Entity
@Table(name="Bookings")
public class Booking {
@Id
@GeneratedValue(strategy=GenerationType.IDENTITY)
private Long id;
@ManyToOne(fetch=FetchType.EAGER)
@JoinColumn(name="user_id")
private User user;
@ManyToOne(fetch=FetchType.EAGER)
@JoinColumn(name="bus_id")
private Bus bus;
@OneToMany(mappedBy="booking",cascade=CascadeType.ALL, fetch=FetchType.EAGER)
private List<Passenger>passengers;
private LocalDate travelDate;
private LocalDateTime bookingDateTime;
private String seatNumbers;
private String status;
public Booking() {
}
public Long getId() {
	return id;
}
public void setId(Long id) {
	this.id = id;
}
public User getUser() {
	return user;
}
public void setUser(User user) {
	this.user = user;
}
public Bus getBus() {
	return bus;
}
public void setBus(Bus bus) {
	this.bus = bus;
}
public List<Passenger> getPassengers() {
	return passengers;
}
public void setPassengers(List<Passenger> passengers) {
	this.passengers = passengers;
}
public LocalDare getTravelDate() {
	return travelDate;
}
public void setTravelDate(LocalDare travelDate) {
	this.travelDate = travelDate;
}
public LocalDateTime getBookingDateTime() {
	return bookingDateTime;
}
public void setBookingDateTime(LocalDateTime bookingDateTime) {
	this.bookingDateTime = bookingDateTime;
}
public String getSeatNumbers() {
	return seatNumbers;
}
public void setSeatNumbers(String seatNumbers) {
	this.seatNumbers = seatNumbers;
}
public String getStatus() {
	return status;
}
public void setStatus(String status) {
	this.status = status;
}

}

