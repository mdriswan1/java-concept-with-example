package jdbc.start;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class FirstDataSource {
	public static void main(String[] args) {
		Connection c=null;
		Connection c2=null;
		
		try {
			
						int i=0;
			while(i<=10) {
				c=PostgresPooledDataSource.getDataSource().getConnection();
				System.out.println(i+"  "+c);
				i++;
				if(i==10) {
					c.close();
				}
			}
			
			
		}catch (SQLException e) {
			// TODO: handle exception
		}
	}
}
