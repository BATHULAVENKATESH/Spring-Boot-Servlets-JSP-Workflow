package com.vcube.dao;

import java.sql.Connection;

import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.vcube.model.LoginModel;
import com.vcube.model.Student;
import com.vcube.utility.DBConnection;

public class StudentDAO implements StudentInterface {

	String status = "failure";
	Connection con;
	
	
	String insertData = "insert into jdbctable(stdid, studentname) values(?,?)";
	String selectData = "select *from jdbcfable where  studentname=?";

	public String insertStudent(Student s) {

		try {

			Connection con = DBConnection.getConnection();

			PreparedStatement ps = con.prepareStatement(insertData);

			ps.setInt(1, s.getStdid());

			ps.setString(2, s.getFirstname());

			int n = ps.executeUpdate();

			if (n > 0) {
				status = "success";
			} else {

				status = "failure";
			}

		}

		catch (Exception e) {
			System.out.println(e);

		}

		return status;

	}
	
	public String selectStudent(LoginModel s) {
	
		try {

			 con = DBConnection.getConnection();

			PreparedStatement ps = con.prepareStatement(selectData);
			
			System.out.println("Welcome to select method");
			ps.setString(2, s.getFirstname());

			ResultSet rs = ps.executeQuery();
			while(rs.next()) {
				
				System.out.println(rs.getString(2));
				
			}
		
	}
		catch(Exception e) {
			
			System.out.println(e);
		}
		return null;

	}
}
