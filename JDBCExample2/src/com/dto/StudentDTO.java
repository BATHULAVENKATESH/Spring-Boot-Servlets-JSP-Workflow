package com.dto;

public class StudentDTO {

	private int stdid;

	private String studentname;

	public void StundetDTO() {

	}

	public int getStdid() {
		return stdid;
	}

	public void setStdid(int stdid) {
		this.stdid = stdid;
	}

	public String getStudentname() {
		return studentname;
	}

	public void setStudentname(String studentname) {
		this.studentname = studentname;
	}

	public void StudentDTO(int stdid, String studentname) {

		this.stdid = stdid;
		this.studentname = studentname;

	}

}
