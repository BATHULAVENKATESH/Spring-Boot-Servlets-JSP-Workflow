package com.example;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

import com.Utility.DBConnection;
import com.dto.StudentDTO;

public class StudentData {

	DBConnection db = new DBConnection();

	public void insertStudent(StudentDTO s) {

		try {

			Connection con = db.getConnection();

			PreparedStatement ps = con.prepareStatement("insert into jdbctable(stdid, studentname) values(?,?)");

			ps.setInt(2, s.getStdid());
			ps.setString(1, s.getStudentname());
			
			// ps.setInt(2, s.getStdid());

			int n = ps.executeUpdate();

			if (n > 0) {

				System.out.println(n + ":rows inserted successfully");
			}

			else {

				System.out.println("somethingwent wrong");
			}

		} catch (Exception e) {

			System.out.println(e);

		}
	}
	
	public void updateStudent(StudentDTO s1) {
		
		try {
			Connection con = db.getConnection();
			
			PreparedStatement ps = con.prepareStatement("update jdbctable set stdid=? where studentname =?");
			ps.setInt(1, s1.getStdid());
			ps.setString(2, s1.getStudentname() );
			int n = ps.executeUpdate();
			
			if(n>0) {
				
				System.out.println(n+":rows updated successfully");
			}
			else {
				
				System.out.println("something went wrong");
			}
			
		}
		catch(Exception e) {
			
			System.out.println(e);
		}
	}
	
	
	public void selectStudents(StudentDTO s2){
		try {
			
			Connection  con =  db.getConnection();
			
			PreparedStatement ps = con.prepareStatement("Select *from jdbctable");
			 
			ResultSet rs = ps.executeQuery();
			
			while(rs.next()) {
				
				//System.out.println(rs.getInt(1));
				//System.out.println(rs.getString(2));
				
				System.out.println(rs.getInt(1)+":"+ ":"+ rs.getString(2));
			}

		}
		catch(Exception e) {
			
			
		}
		
	}
	
	public void updateStudentById(int x) {
		
		try {
		Connection  con = db.getConnection();
		
		PreparedStatement ps = con.prepareStatement("select *from jdbctable where stdid=?");
		
		 ps.setInt(1, x);
		 
		 ResultSet rs = ps.executeQuery();
		 
		 while(rs.next()) {
			 
			 System.out.println(rs.getInt(1)+":"+ ":"+ rs.getString(2));
		 }
		
		}
		
		catch(Exception e) {
			
			System.out.println(e);
		}
		
	}

}
