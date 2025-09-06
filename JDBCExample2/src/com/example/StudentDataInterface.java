package com.example;

import com.dto.StudentDTO;

interface StudentDataInterface {
	 
	 public void insertStudent(StudentDTO s);
	 public void updateStudent(StudentDTO s1);
	 public void selectStudents(StudentDTO s3);
	 public void updateStudentById(int x);
	
}
