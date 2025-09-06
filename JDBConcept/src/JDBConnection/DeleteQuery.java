		package JDBConnection;

		import java.sql.Connection;
		import java.sql.DriverManager;
		import java.sql.Statement;

		public class DeleteQuery {

		    public static void main(String[] args) {
		        try {
		            // Loading the Driver
		            Class.forName("com.mysql.cj.jdbc.Driver");
		            
		            // Establishing Connection
		            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/forJDBC", "root", "root");

		            // Creating statement
		            Statement st = con.createStatement();

		            // Execute DELETE query
		            int n = st.executeUpdate("DELETE FROM jdbctable WHERE stdid = 12");
		            if (n > 0) {
		                System.out.println(n + ": row(s) deleted successfully");
		            } else {
		                System.out.println("No rows found to delete!");
		            }
		        } catch (Exception e) {
		            e.printStackTrace();
		        }
	}

}
