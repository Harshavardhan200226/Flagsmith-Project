package com.bus.reservation.DTO;

import java.time.LocalDate;
import java.util.List;

public class bookingRequestDTO{
	private long busId;
	private String fromLocation;
	private String toLocation;
	private LocalDate travelDate;
	private List<PassengerDTO>passengers;
	public bookingRequestDTO(long busId, String fromLocation, String toLocation, LocalDate travelDate, List<PassengerDTO>passengers) {
		this.busId=busId;
		this.toLocation=toLocation;
		this.fromLocation=fromLocation;
		this.travelDate=travelDate;
		this.passengers=passengers;
	}
	public long getBusId() {
		return busId;
	}
	public void setBusId(long busId) {
		this.busId = busId;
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
	public LocalDate getTravelDate() {
		return travelDate;
	}
	public void setTravelDate(LocalDate travelDate) {
		this.travelDate = travelDate;
	}
	public List<PassengerDTO> getPassengers() {
		return passengers;
	}
	public void setPassengers(List<PassengerDTO> passengers) {
		this.passengers = passengers;
	}
	@Override
	public String toString() {
		return "bookingRequestDTO [busId=" + busId + ", fromLocation=" + fromLocation + ", toLocation=" + toLocation
				+ "]";
	}
	
}
