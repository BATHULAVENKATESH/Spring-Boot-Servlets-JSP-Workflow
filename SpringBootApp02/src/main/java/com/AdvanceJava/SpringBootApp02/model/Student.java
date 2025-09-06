package com.AdvanceJava.SpringBootApp02.model;


// how spring boot finds the model class 
/* Component Scanning and Model Classes
Although model classes are not automatically discovered like controllers, services, or repositories, they are still included as part of your Spring Boot application's component scanning process in one of two ways:
Automatic Component Scanning for @Entity Classes: If you are using Spring Data JPA, Spring Boot will automatically scan for @Entity classes and create database mappings for them. 
This process is triggered by the presence of the @SpringBootApplication annotation (which includes @ComponentScan by default). This scanning finds classes with JPA annotations like @Entity and makes them part of the application context.
Manual Inclusion of Model Classes: While Spring Boot can automatically find entities, other types of model classes (non-JPA) are typically used directly in the controller, service, or other layers, and they don't require special annotations.
These classes are just used as data carriers between the layers.
*/

public class Student {
	
	private int sid;
	private String sname;
	private int age;
	
	public Student(int sid, String sname, int age) {
		
		this.sid = sid;
		this.sname = sname;
		this.age = age;
		
	}
	public Student() {
		
	}
	
	public int getSid() {
		return sid;
	}
	
	public void setSid(int sid) {
		this.sid = sid;
	}
	
	public String getSname() {
		return sname;
	}
	
	public void setSname(String sname) {
		this.sname = sname;
	}
	
	public int getAge() {
		return age;
	}
	
	public void setAge(int age) {
		this.age = age;
	}
	
	
}
