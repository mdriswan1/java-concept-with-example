package jdbc.start;

import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ResultSetMetaData {
	
	public static void main(String[] args) {
		Connection c=null;
		String sql="select * from employee where emp_id=?";
		try {
			c=CreateConnection.getConnection();
			PreparedStatement ps=c.prepareStatement(sql);
			ps.setInt(1, 1);
			
			DatabaseMetaData dbmeta=c.getMetaData();
			System.out.println(dbmeta.getDatabaseMajorVersion());
			System.out.println(dbmeta.getDatabaseMinorVersion());
			System.out.println(dbmeta.getDatabaseProductName());
			System.out.println(dbmeta.getDatabaseProductVersion());
			System.out.println("==================================");
			ResultSet table=dbmeta.getTables(null, "public", "%", new String[] {"TABLE"});
			while(table.next()) {
				System.out.println("Table : "+table.getString("TABLE_NAME"));
			}
			
			
			ResultSet rs=ps.executeQuery();
			java.sql.ResultSetMetaData meta=rs.getMetaData();
			
			
			int cloumnCount =meta.getColumnCount();
			System.out.println("number of column : "+cloumnCount);
			
			
			
			System.out.println("\n column details: ");
			
			for(int i=1;i<=cloumnCount;i++) {
				System.out.println(
						"column "+i+" : "+
				"label = "+meta.getColumnLabel(i)+
				"type ="+meta.getColumnLabel(i)+
				", Nullable = "+
				(meta.isNullable(i)==java.sql.ResultSetMetaData.columnNullable)
						);
			}
			System.out.println("n/-------------------------------------------");
			System.out.println("Employee Data ");
			System.out.println("---------------------------------------------");
			
			
		}catch (SQLException e) {
			e.printStackTrace();
			// TODO: handle exception
			
		}
	}
}
