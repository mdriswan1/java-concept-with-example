package jdbc.start;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Procedure2 {
	public static void main(String[] args) {
		Connection c=null;
		try {
			c=CreateConnection.getConnection();
			c.setAutoCommit(false);
			CallableStatement cs=c.prepareCall("CALL get_employees_by_department(?,?)");
			cs.setInt(1, 1);
			cs.setNull(2, java.sql.Types.REF_CURSOR);
			cs.registerOutParameter(2, java.sql.Types.REF_CURSOR);
			
			boolean flag=cs.execute();
			System.out.println(flag);
			
			ResultSet rs=(ResultSet) cs.getObject(2);		
			while(rs.next()) {
				int id=rs.getInt("emp_id");
				String name=rs.getString("emp_name");
				double sal=rs.getDouble("salary");
				
				System.out.println(id +" "+name+ " "+sal+" ");
				
			}
			
		}catch (SQLException e) {
			e.printStackTrace();
			// TODO: handle exception
		}
	}
}
