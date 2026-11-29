package com.normal.model;
import jakarta.annotation.Generated;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
@Entity
@Table(name="customers")
class Customer{
	@Id
	private int id;
	@Column
	private String cusName;
	@Column
	private String cusAdd;
	@Column
	private int LPA;
	@Column
	private String Role;
	@Column
	private String company;
	Customer(int id, String cusName, String cusAdd, int LPA){
		this.id=id;
		this.cusName=cusName;
		this.cusAdd=cusAdd;
		this.LPA=LPA;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getCusName() {
		return cusName;
	}
	public void setCusName(String cusName) {
		this.cusName = cusName;
	}
	public String getCusAdd() {
		return cusAdd;
	}
	public void setCusAdd(String cusAdd) {
		this.cusAdd = cusAdd;
	}
	public int getLPA() {
		return LPA;
	}
	public void setLPA(int lPA) {
		LPA = lPA;
	}
	public String getRole() {
		return Role;
	}
	public void setRole(String role) {
		Role = role;
	}
	public String getCompany() {
		return company;
	}
	public void setCompany(String company) {
		this.company = company;
	}
	
}