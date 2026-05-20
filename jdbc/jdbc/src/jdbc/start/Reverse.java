package jdbc.start;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Reverse {
	public static void main(String[] args) {
		Connection c=null;
		try {
			c=CreateConnection.getConnection();
			PreparedStatement st=c.prepareStatement("select * from employee",ResultSet.TYPE_SCROLL_SENSITIVE,ResultSet.CONCUR_READ_ONLY);
			ResultSet rs=st.executeQuery();			
			while(rs.next()) {
				int id=rs.getInt("emp_id");
				String name=rs.getString("emp_name");
				double sal=rs.getDouble("salary");
				String email=rs.getString("email");
				System.out.println(id +" "+name+ " "+sal+" "+email);
				
			}
			System.out.println("-----------reverse----------------");
			while(rs.previous()) {
				int id=rs.getInt("emp_id");
				String name=rs.getString("emp_name");
				double sal=rs.getDouble("salary");
				String email=rs.getString("email");
				System.out.println(id +" "+name+ " "+sal+" "+email);
			}
			
			rs.absolute(5);
			System.out.println("fifth row employee== "+
			rs.getInt("emp_id")+" "+rs.getString("emp_name")+ " "+rs.getDouble("salary"));
		}catch (SQLException e) {
			// TODO: handle exception
		}finally {
			CreateConnection.closeConnection(c);
		}
	}
}
