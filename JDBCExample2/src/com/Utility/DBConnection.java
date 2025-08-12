package com.Utility;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Driver;

public class DBConnection {
	
	Connection con;

	public Connection getConnection() {

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			con = DriverManager.getConnection("jdbc:mysql://localhost:3306/forjdbc", "root", "root");
		
		} catch (Exception e) {
			System.out.println(e);
		}
		return con;
	}
}
