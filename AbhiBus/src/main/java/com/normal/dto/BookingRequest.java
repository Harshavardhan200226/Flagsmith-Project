package com.normal.dto;
import java.time.LocalDate;
import java.util.List;

public class BookingRequest {
    private Long busId;
    private List<PassengerDTO> passengers;
    private String fromLocation;
    private String toLocation;
    private LocalDate travelDate;

    public Long getBusId() { return busId; }
    public void setBusId(Long busId) { this.busId = busId; }
    public List<PassengerDTO> getPassengers() { return passengers; }
    public void setPassengers(List<PassengerDTO> passengers) { this.passengers = passengers; }
	public LocalDate getTravelDate() {
		return travelDate;
	}
	public void setTravelDate(LocalDate travelDate) {
		this.travelDate=travelDate;
	}
	
}