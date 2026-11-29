package com.simpledemo;

public class nenebhai {
    public String name;
    public int id;
    public int telugu, hindi, english, maths, science,social;
    public double average;
    public int total;
    public String grade;
    nenebhai(String name, int id, int telugu, int hindi, int english, int maths, int science, int social){
    	this.name=name;
    	this.id=id;
    	this.telugu=telugu;
    	this.hindi=hindi;
    	this.english=english;
    	this.maths=maths;
    	this.science=science;
    this.social=social;
    }
    public String getName() {
    	return name;
    }
    public void setName() {
    	this.name=name;
    }
    public int getId() {
    	return id;
    }
    public void setId() {
    	this.id=id;
    }
    public int getTelugu() {
    	return telugu ;
    }
    public void setTelugu() {
    	this.telugu=telugu;
    }
    public int getHindi(){
    	return hindi ;
    }
    public void setHindi() {
    	this.hindi=hindi;
    }
    public int getEnglish() {
    	return english ;
    }
    public void setEnglish() {
    	this.english=english;
    }
    public int getMaths() {
    	return maths ;
    }
    public void setMaths() {
    	this.maths=maths;
    }
    public int getScience() {
    	return science ;
    }
    public void setScience() {
    	this.science=science;
    }
    public int getSocial() {
    	return social;
    }
    public void setSocial() {
    	this.social=social;
    }
}
