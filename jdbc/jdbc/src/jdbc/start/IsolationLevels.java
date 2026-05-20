package jdbc.start;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class IsolationLevels {
	public static void main(String[] args) {
			Connection c=null;
			String sql="select * from employee where emp_id=?";
			String sql2="select count(*) as count from employee";
			try {
				c=CreateConnection.getConnection();
				c.setTransactionIsolation(Connection.TRANSACTION_REPEATABLE_READ);
				PreparedStatement ps=c.prepareStatement(sql);
				
				PreparedStatement ps2=c.prepareStatement(sql2);
				
				ps.setInt(1, 3);
				ResultSet rs=ps.executeQuery();
				while(rs.next()) {
					System.out.println("salary "+rs.getDouble("salary"));
				}
				ResultSet rs1=	ps2.executeQuery();
				while(rs1.next()) {
					System.out.println("count first time : "+rs1.getInt("count"));
				}
				
			}catch (SQLException e) {
				// TODO: handle exception
			}
	}
}
      