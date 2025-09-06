package com.AdvanceJava.SpringBootExmple01.model;

public class Employee {

	private int eid;
	private String fname;
	private String lname;
	private double sal;

	public Employee(int eid, String fname, String lname, double sal) {

		this.eid = eid;

		this.fname = fname;
		this.lname = lname;
		this.sal = sal;
	}

	public int getEid() {
		return eid;
	}

	public void setEid(int eid) {
		this.eid = eid;
	}

	public String getFname() {
		return fname;
	}

	public void setFname(String fname) {
		this.fname = fname;
	}

	public String getLname() {
		return lname;
	}

	public void setLname(String lname) {
		this.lname = lname;
	}

	public double getSal() {
		return sal;
	}

	public void setSal(double sal) {
		this.sal = sal;
	}
	


}
