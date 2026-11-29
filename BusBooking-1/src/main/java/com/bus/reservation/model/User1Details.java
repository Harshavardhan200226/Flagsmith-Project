package com.bus.reservation.model;

public class User1Details {
	private String username;
	private String password;
	User1Details(){
	}
	User1Details(String username, String password){
		this.username=username;
		this.password=password;
	}
	public String getUserName() {
		return username;
	}
	public void setUserName(String username) {
		this.username=username;
	}
	public String getPassword() {
		return username;
	}
	public void setPassword() {
		this.password=password;
	}
	@Override
	public String toString() {
		return "User1Details [username=" + username + ", password=" + password + "]";
	}
}
	
