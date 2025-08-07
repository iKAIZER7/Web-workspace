package com.coforge.training.hibernateweb;

import java.util.Date;

//Inheritance Mapping
public class Candidate extends Person {
	private Date joiningDate;
	private String departmentName;
	public Candidate(String firstName, String lastName,Date joiningDate, String departmentName) {
		super(firstName, lastName);
		this.joiningDate = joiningDate;
		this.departmentName = departmentName;
	}
	public Date getJoiningDate() {
		return joiningDate;
	}
	public void setJoiningDate(Date joiningDate) {
		this.joiningDate = joiningDate;
	}
	public String getDepartmentName() {
		return departmentName;
	}
	public void setDepartmentName(String departmentName) {
		this.departmentName = departmentName;
	}
	

}
