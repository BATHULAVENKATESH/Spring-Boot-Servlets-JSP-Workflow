package com.EncapsulationWithAbstraction;

public class EncapsulationDataHiding {

	private String studentName;
	private int studentRollNo;

	public String getStudentName() {
		return studentName;
	}

	public void setStudentName(String studentName) {
		this.studentName = studentName;
	}

	public int getStudentRollNo() {
		return studentRollNo;
	}

	public void setStudentRollNo(int studentRollNo) {
		this.studentRollNo = studentRollNo;
	}

//	private int sRollNumber;
//
//	private String sStudentName;
//
//	// DTO Class to
//
//	public int getRollNumber() {
//
//		return sRollNumber;
//	}
//
//	public void setRollNumber(int sRollNumber) {
//
//		this.sRollNumber = sRollNumber;
//
//	}
//
//	public String getStudentName() {
//
//		return sStudentName;
//	}
//
//	public void setStudentName(String sStudentName) {
//
//		this.sStudentName = sStudentName;
//
//	}

	public static void main(String[] args) {

		EncapsulationDataHiding vs = new EncapsulationDataHiding();

	}

}
