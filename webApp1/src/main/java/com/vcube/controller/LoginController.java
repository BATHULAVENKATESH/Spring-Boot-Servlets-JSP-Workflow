package com.vcube.controller;

import java.io.IOException;

import com.vcube.dao.StudentDAO;
import com.vcube.model.LoginModel;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/login")
public class LoginController extends HttpServlet {
	
	public void LoginController() {
		
	}
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) {
		
		String firstname = request.getParameter("firstname");
		
		RequestDispatcher rd = request.getRequestDispatcher("/index.html");
        
		LoginModel l = new LoginModel();		
		
		l.setFirstname(firstname);
		
		
	}

	

}
