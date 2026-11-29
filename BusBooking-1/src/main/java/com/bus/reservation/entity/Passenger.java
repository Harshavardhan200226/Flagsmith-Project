package com.bus.reservation.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name="passengers")
@Data
public class Passenger {
	private long id;
   private String name;
   private int age;
   private String gender;
   @ManyToOne(fetch=FetchType.LAZY)
   @JoinColumn(name="bookings1_id")
   @JsonIgnore
   private bookings1 booking;
   public Passenger() {
	   public Long getId() {
		   return id;
	   }
	   public void setId(Long id) {
		   this.id=id;
	   }
	   public String getName() {
		   return name;
	   }
	   public void setName(String name) {
		   this.name=name;
	   }
	   public String getgender() {
		   return gender;
	   }
	   public void setgender(String gender) {
		   this.gender=gender;
	   }
	   public int getage() {
		   return age;
	   }
	   public void setage() {
		   this.age=age;
	   }
	   public string getbooking() {
		   return booking;
	   }
	   public void setbooking() {
		   this.booking=booking;
	   }
   @Override
   public String toString() {
	return "Passenger [id=" + id + ", name=" + name + ", age=" + age + ", gender=" + gender + ", booking=" + booking
			+ "]";
   }  
}
