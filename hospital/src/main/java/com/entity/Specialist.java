package com.entity;

public class Specialist {

	private int id;
	private String specilaistName;

	public  Specialist() {

		super();
	}

	public Specialist(int id, String specialistName) {
        
		super();
		this.id = id;
		this.specilaistName = specialistName;

	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getSpecilaistName() {
		return specilaistName;
	}

	public void setSpecilaistName(String specilaistName) {
		this.specilaistName = specilaistName;
	}
	
	
}
