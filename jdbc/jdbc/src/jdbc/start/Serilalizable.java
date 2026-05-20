package jdbc.start;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Serilalizable {
	public static void main(String[] args) throws InterruptedException {
		Connection c=null;
		try {
			c=CreateConnection.getConnection();
			c.setTransactionIsolation(Connection.TRANSACTION_SERIALIZABLE);
			String sql="select * from employee";
			PreparedStatement ps=c.prepareStatement(sql);
			ResultSet rs=ps.executeQuery();
			while(rs.next()) {
				System.out.println("salary "+rs.getDouble("salary"));
			}
			Thread.sleep(10000);
			
			rs=ps.executeQuery();
			while(rs.next()) {
				System.out.println("salary "+rs.getDouble("salary"));
			}
			
		}catch (SQLException e) {
			// TODO: handle exception
		}
	}
}
