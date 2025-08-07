package com.coforge.training.hibernateweb;

public class Person {
	
	private Long personId;
	private String firstname;
	private String lastname;
	public Person() {
		
	}
	public Person(String firstname, String lastname) {
		super();
		this.firstname = firstname;
		this.lastname = lastname;
	}
	public Long getPersonId() {
		return personId;
	}
	public String getFirstname() {
		return firstname;
	}
	public String getLastname() {
		return lastname;
	}
	public void setPersonId(Long personId) {
		this.personId = personId;
	}
	public void setFirstname(String firstname) {
		this.firstname = firstname;
	}
	public void setLastname(String lastname) {
		this.lastname = lastname;
	}
	
	
}
