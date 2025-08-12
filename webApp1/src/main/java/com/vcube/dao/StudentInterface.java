package com.vcube.dao;

import com.vcube.model.LoginModel;
import com.vcube.model.Student;

public interface StudentInterface {
	
	public  String insertStudent(Student s);
	
	//public String selectStudent(Student s);

	//String selectStudent(Student s);

	String selectStudent(LoginModel s);
	
    /* update
     * update all
     * insert all
     * select 
     * select all
     * ect..
     */

}
