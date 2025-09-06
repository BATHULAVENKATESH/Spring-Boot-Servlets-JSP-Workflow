package com.adminservlet;

import java.io.IOException;

import com.dao.DoctorDao;
import com.db.DBConnect;
import com.entity.Doctor;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;


@WebServlet("/updateDoctorValue")
public class UpdateDoctor  extends HttpServlet{
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		try {
			
			
			String fullName = req.getParameter("fullname");
			String dob = req.getParameter("dob");
			String qualification = req.getParameter("qualification");
			String specialist = req.getParameter("specialist");
			String email = req.getParameter("email");
			String mobile = req.getParameter("mobno");
			String password = req.getParameter("password");
			int id = Integer.parseInt(req.getParameter("id"));
	

			Doctor d = new Doctor(id, fullName, dob, qualification, specialist, email, mobile, password);

			DoctorDao dao = new DoctorDao(DBConnect.getConn());

			HttpSession session = req.getSession();

			if (dao.updateDoctor(d)) {

				session.setAttribute("sucMsg", "Doctor Upadated successfully");
				resp.sendRedirect("admin/view_doctor.jsp");
			} else {

				session.setAttribute("errorMsg", "Something wrong at server");
				resp.sendRedirect("admin/view_doctor.jsp");
			}
		} catch (Exception e) {

			e.printStackTrace();
		}

	}


}
