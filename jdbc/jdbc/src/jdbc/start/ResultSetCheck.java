package jdbc.start;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class ResultSetCheck {
	public static void main(String[] args) {
		String sql="select * from employee where emp_id=?";
		Connection c=null;
		
		PreparedStatement st=null;
		try {
			c=CreateConnection.getConnection();
			st=c.prepareStatement(sql);
			st.setFetchSize(2);
			st.setInt(1, 2);
			ResultSet rs=st.executeQuery();
			while(rs.next()) {
				double salary=rs.getDouble("salary");
				if(rs.wasNull()) {
					System.out.println("salary is null ");
				}
				String email=rs.getString("email");
				if(rs.wasNull()) {
					System.out.println("email is null ");
				}
				
				System.out.println(rs.getString("emp_name")+ " "+rs.getString("email")+
						" "+rs.getDouble("salary"));
			}
			
			
		}catch (SQLException e) {
			System.out.println(e.getMessage());
			// TODO: handle exception
		}finally {
			CreateConnection.closeConnection(c);
			System.out.println("closed successfully ");
		}
	}
}
