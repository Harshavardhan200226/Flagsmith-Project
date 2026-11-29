package com.bus.reservation.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="buses")
public class Bus{
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long busId;
	private String busType;
	private String fromLocation;
	private String toLocation;
	private Integer totalseats;
	private Double fare;
	private LocalDateTime departureTime;
	private LocalDateTime arrivalTime;
	public Bus() {
	}
	public Long getBusId() {
		return busId;
	}
	public void setBusId(Long busId) {
		this.busId = busId;
	}
	public String getBusType() {
		return busType;
	}
	public void setBusType(String busType) {
		this.busType = busType;
	}
	public String getFromLocation() {
		return fromLocation;
	}
	public void setFromLocation(String fromLocation) {
		this.fromLocation = fromLocation;
	}
	public String getToLocation() {
		return toLocation;
	}
	public void setToLocation(String toLocation) {
		this.toLocation = toLocation;
	}
	public Integer getTotalseats() {
		return totalseats;
	}
	public void setTotalseats(Integer totalseats) {
		this.totalseats = totalseats;
	}
	public Double getFare() {
		return fare;
	}
	public void setFare(Double fare) {
		this.fare = fare;
	}
	public LocalDateTime getDepartureTime() {
		return departureTime;
	}
	public void setDepartureTime(LocalDateTime departureTime) {
		this.departureTime = departureTime;
	}
	public LocalDateTime getArrivalTime() {
		return arrivalTime;
	}
	public void setArrivalTime(LocalDateTime arrivalTime) {
		this.arrivalTime = arrivalTime;
	}
	@Override
	public String toString() {
		return "Bus [busId=" + busId + ", busType=" + busType + ", fromLocation=" + fromLocation + ", toLocation="
				+ toLocation + ", totalseats=" + totalseats + ", fare=" + fare + "]";
	}
	
}
