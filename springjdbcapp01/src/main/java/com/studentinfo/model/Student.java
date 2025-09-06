package com.studentinfo.model;

public class Student {
	
	private int sid;
	private String firstname;
	private String lastname;
	private int age;
	private int phone;
	
	public int getSid() {
		return sid;
	}
	public void setSid(int sid) {
		this.sid = sid;
	}
	
	public String getFirstname() {
		return firstname;
	}
	
	public void setFirstname(String firstname) {
		this.firstname = firstname;
	}
	
	public String getLastname() {
		return lastname;
	}
	
	public void setLastname(String lastname) {
		this.lastname = lastname;
	}
	public int getAge() {
		return age;
	}
	
	public void setAge(int age) {
		this.age = age;
	}
	
	public int getPhone() {
		return phone;
	}
	public void setPhone(int phone) {
		this.phone = phone;
	}
	public Student(int sid, String firstname, String lastname, int age, int phone) {
		super();
		this.sid = sid;
		this.firstname = firstname;
		this.lastname = lastname;
		this.age = age;
		this.phone = phone;
	}
	
	public Student() {
		
		
	}


}
