package jdbc.start;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class CreatedTable {
	public static void main(String[] args) {
		Connection con=null;
		try {
			 con=CreateConnection.getConnection();
			 System.out.println("hai");
			String createTable="create table project (project_id int generated always as identity primary key,project_name varchar(100))";
			Statement st=con.createStatement();
			int cr=	st.executeUpdate(createTable);
			System.out.println("craeted successfully");
			
		}catch (SQLException e) {
			// TODO: handle exception
		}finally {
			CreateConnection.closeConnection(con);
			
		}
	}
}
