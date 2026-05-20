package jdbc.start;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Transaction {
	public static void main(String[] args) {
		Connection c=null;
		try {
			c=CreateConnection.getConnection();
			c.setAutoCommit(false);
			c.setTransactionIsolation(Connection.TRANSACTION_READ_UNCOMMITTED);
			String sql="select * from employee where emp_id=?";
			PreparedStatement ps=c.prepareStatement(sql);
			ps.setInt(1, 1);
			ResultSet rs=ps.executeQuery();
			
			
			while(rs.next()) {
				System.out.println("emp id "+rs.getInt("emp_id")+
						"emp name : "+rs.getString("emp_name")
						+"salary : "+rs.getInt("salary")
						);
			}
		}catch (SQLException e) {
			// TODO: handle exception
		}
	}
}
