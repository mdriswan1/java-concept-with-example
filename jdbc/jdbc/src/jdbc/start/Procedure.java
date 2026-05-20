package jdbc.start;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Procedure {
	public static void main(String[] args) {
		Connection c=null;
		try {
			c=CreateConnection.getConnection();
			CallableStatement cs=c.prepareCall("call update_salary_by_department(?)");
			cs.setInt(1, 3);
			cs.execute();
			PreparedStatement st=c.prepareStatement("select * from employee",ResultSet.TYPE_SCROLL_SENSITIVE,ResultSet.CONCUR_READ_ONLY);
			ResultSet rs=st.executeQuery();			
			while(rs.next()) {
				int id=rs.getInt("emp_id");
				String name=rs.getString("emp_name");
				double sal=rs.getDouble("salary");
				String email=rs.getString("email");
				System.out.println(id +" "+name+ " "+sal+" "+email);
				
			}
			
		}catch (SQLException e) {
			// TODO: handle exception
		}
		
	}
}
