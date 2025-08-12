package com.EncapsulationWithAbstraction;

public class EncapsulationDataHiding2 {

	public static void main(String[] args) {

		EncapsulationDataHiding object = new EncapsulationDataHiding();

		// Modifying the data with the help of setters

		object.setStudentName("venky");

		object.setStudentRollNo(10);

		// Reading the data with the help of getters.
		System.out.println(object.getStudentRollNo());

		System.out.println(object.getStudentName());

		// Accessing private data fields outside class is not possible

		// object.sRollNumber=12;

		// object.sStudentName="name";

	}

}
