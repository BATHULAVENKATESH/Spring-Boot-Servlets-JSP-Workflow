package JDBConnection;

import java.sql.Connection;

import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.Statement;

public class StudentData {

	public static void main(String[] args) {
		try {
		//Loading the Driver
		Class.forName("com.mysql.cj.jdbc.Driver");
		//Connection establish
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/forJDBC", "root", "root");
		
		//Creating statement
	//	Statement st = con.createStatement();
	//	int n = st.executeUpdate("insert into jdbctable(stdid, studentname) values(12, 'Venky')");
		
		// PreparedStatement way to escape from hackers
		PreparedStatement st = con.prepareStatement("insert into jdbctable(stdid, studentname) values(?, ?)");
		
		st.setInt(1, 1200);
		st.setString(2, "virat");
		int n = st.executeUpdate();

		if(n>0) {
			System.out.println(n + ":  row(s) inserted successfully");
		}
		else{
			System.out.println("Something went Wrong!!!");
		}
	}
		catch(Exception e) {
			
			System.out.println();
	
		}
		
	}

}
