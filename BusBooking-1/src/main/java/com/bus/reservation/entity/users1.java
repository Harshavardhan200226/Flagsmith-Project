package com.bus.reservation.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name="users1")
@Data
public class users1 {
	private long id;
	private String username;
	private String password;
	private String role;
}
