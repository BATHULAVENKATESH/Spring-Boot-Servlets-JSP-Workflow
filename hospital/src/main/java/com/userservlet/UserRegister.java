package com.userservlet;

import java.io.IOException;

import com.dao.UserDao;
import com.db.DBConnect;
import com.entity.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;


@WebServlet("/user_register")
public class UserRegister extends HttpServlet {

	protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {

		try {
			String full_name = req.getParameter("full_name");
			
			String email = req.getParameter("email");
			
			String password = req.getParameter("password");

			User u = new User(full_name, email, password);

			UserDao dao = new UserDao(DBConnect.getConn());
             
			HttpSession session = req.getSession();
			
			boolean f = dao.register(u);
			

			if(f) {
				session.setAttribute("sucMsg", "Register Successfully");
				res.sendRedirect("signup.jsp");
			}
			else {
				session.setAttribute("errorMsg", "something went wrong");
				res.sendRedirect("signup.jsp");
			}
			
			
		} catch (Exception e) {

			e.printStackTrace();
		}
		
	}

}