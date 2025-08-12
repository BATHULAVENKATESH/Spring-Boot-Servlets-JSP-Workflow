package com.vcube.controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import com.vcube.dao.StudentDAO;
import com.vcube.model.Student;

@WebServlet("/registration")
public class StudentController extends HttpServlet {

	public void StudentController() {

	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		System.out.println("HTTP Servlet!!!");

	//	String firstname = request.getParameter("firstname");
		int stdid = Integer.parseInt(request.getParameter("stdid"));
		String firstname = request.getParameter("firstname");

		System.out.println("Danyavad"+ stdid+ "Hello!!" + firstname);

		Student s = new Student();
		
        s.setStdid(stdid);
		s.setFirstname(firstname);
	
		System.out.println(s);
		
		StudentDAO sd = new StudentDAO();
		
	    String status =	sd.insertStudent(s);
	    
	    System.out.println(status);
	    
	    if(status.equals("success")) {
	    	
	    	RequestDispatcher rd = request.getRequestDispatcher("/login.html");
	 
	    	rd.include(request, response);
	    
	    }
	    else {
	    	RequestDispatcher rd = request.getRequestDispatcher("/index.html");
	          
	    	rd.include(request, response);
	    }
	    

	}

}
