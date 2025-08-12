package com.example;

import com.dto.StudentDTO;

public class JDBCExample {

	public static void main(String[] args) {

		StudentData sd = new StudentData();

		// sd.insertStudent();
		// sd.updateStudent();

		// sd.selectStudents();

		// sd.updateStudentById(1300);

		StudentDTO st = new StudentDTO();

		st.setStdid(130);

		st.setStudentname("123");
		
		//sd.insertStudent(st);
		

		 sd.updateStudent(st);
		 
		// sd.selectStudents(st);
		 
		// sd.updateStudentById(1200);
		 
		 
		
		

	}

}
