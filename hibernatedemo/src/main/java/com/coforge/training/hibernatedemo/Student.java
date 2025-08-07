package com.coforge.training.hibernatedemo;
/*
 * Entity class for Hibernate using Annotation Configuration
 */

import jakarta.persistence.*;

@Entity
public class Student {

	 
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int rollNumber;
	 private String name,branch;
	 @Column(name="score")
    private double marks;
	
	 
	 public int getRollNumber() {
		return rollNumber;
	}
	public void setRollNumber(int rollNumber) {
		this.rollNumber = rollNumber;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getBranch() {
		return branch;
	}
	public void setBranch(String branch) {
		this.branch = branch;
	}
	public double getMarks() {
		return marks;
	}
	public void setMarks(double marks) {
		this.marks = marks;
	}
    

}
