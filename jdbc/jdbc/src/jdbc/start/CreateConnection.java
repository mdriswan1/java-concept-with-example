package jdbc.start;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class CreateConnection {
	public static Connection getConnection() throws SQLException {
		
			Connection con=DriverManager.getConnection("jdbc:postgresql://localhost:5432/riswann","postgres","postgres");

			return con;
	}
	public static void closeConnection(Connection con) {
		try {
			if(con!=null)
				con.close();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		
	}
	
	
	public static void closeStatement(Statement std) {
		try {
			if(std!=null)
				std.close();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		
	}
}
  