package com.vcube.model;

public class Student {

	
	private int stdid;
	
	private String firstname;
	
	public int getStdid() {
		return stdid;
	}
	public void setStdid(int stdid) {
		this.stdid = stdid;
	}


	public String getFirstname() {
		return firstname;
	}
	public void Student() {}

	public void setFirstname(String firstname) {
		this.firstname = firstname;
	}

	public String toString() {
		return firstname;

	}

	public void Student(int stdid, String firstname) {

		this.stdid = stdid;
		this.firstname = firstname;

	}
}
