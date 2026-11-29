package com.bus.reservation.model;

import java.util.List;

public class BookingRequest {
      private long id;
      private  int bus_id;
      private int fromLocation;
      private int toLocation;
      private int LocalDate;
      private List<PassengerDTO> Passenger;
      BookingRequest(long id, int bus_id, int fromLocation, int toLocation, int LocalDate,List<PassengerDTO>passengers){
    	  super();
      this.id=id;
      this.bus_id=bus_id;
      this.fromLocation=fromLocation;
      this.toLocation=toLocation;
      this.LocalDate=LocalDate;
      this.Passenger=Passenger;
      }
	  public long getId() {
		  return id;
	  }
	  public void setId(long id) {
		  this.id = id;
	  }
	  public int getBus_id() {
		  return bus_id;
	  }
	  public void setBus_id(int bus_id) {
		  this.bus_id = bus_id;
	  }
	  public int getFromLocation() {
		  return fromLocation;
	  }
	  public void setFromLocation(int fromLocation) {
		  this.fromLocation = fromLocation;
	  }
	  public int getToLocation() {
		  return toLocation;
	  }
	  public void setToLocation(int toLocation) {
		  this.toLocation = toLocation;
	  }
	  public int getLocalDate() {
		  return LocalDate;
	  }
	  public void setLocalDate(int localDate) {
		  LocalDate = localDate;
	  }
	  public List<PassengerDTO> getPassengers() {
		  return getPassengers();
	  }
	  public void setPassenger(List<PassengerDTO> passenger) {
		  this.Passenger = passenger;
	  }
      
}
