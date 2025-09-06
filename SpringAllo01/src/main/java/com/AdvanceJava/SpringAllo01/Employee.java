package com.AdvanceJava.SpringAllo01;

public class Employee {

	int eid;

	String empName;

	public int getEid() {
		return eid;
	}

	public void Display() {

		System.out.println("this is eid" + eid);
		System.out.println("this is empName" + empName);

	}

	public void supply() {

		System.out.println("this is eid" + eid);

	}

	public Employee() {

		System.out.println("no args constructor");
	}

	public Employee(int eid, String empName) {

		System.out.println("two args constructor");
		this.eid = eid;
		this.empName = empName;
	}

	public Employee(int eid) {

		System.out.println("one args constructor");
		this.eid = eid;
	}

	public void setEid(int eid) {
		this.eid = eid;
	}

	public String getEmpName() {
		return empName;
	}

	public void setEmpName(String empName) {
		this.empName = empName;
	}

}
