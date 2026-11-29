package com.studentmarksreport.entity;
import jakarta.persistence.*;
@Entity
public class Student {
@Id 
	private int roll;
	private String name;
	private int telugu;
	private int hindi;
	private int english;
	private int maths;
	private int social;
	public int getRoll() {
		return roll;
	}
	public void setRoll() {
		this.roll=roll;
	}
	public String getName() {
		return name;
	}
	public void setName(String string) {
		this.name=name;
	}
	public int getTelugu() {
		return telugu;
	}
	public void setTelugu(int i) {
		this.telugu=telugu;
	}
	public int getHindi() {
		return hindi;
	}
	public void setHindi(int i) {
		this.hindi=hindi;
	}
	public int getEnglish() {
		return english;
	}
	public void setEnglish(int i) {
		this.english=english;
	}
	public int getMaths() {
		return maths;
	}
	public void setMaths(int i) {
		this.maths=maths;
	}
	public int getSocial() {
		return social;
	}
	public void setSocial(int i) {
		this.social=social;
	}
}
