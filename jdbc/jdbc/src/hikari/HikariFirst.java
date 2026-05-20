package hikari;

import java.sql.Connection;
import java.sql.SQLException;

import javax.naming.InitialContext;
import javax.naming.NamingException;
import javax.sql.DataSource;

import jdbc.start.PostgresPooledDataSource;

public class HikariFirst {
	public static void main(String[] args) {
		Connection c = null;

		try {

			
			InitialContext context = null;
			DataSource ds=(DataSource) context.lookup("hikari");
			c=ds.getConnection();

		} catch (NamingException | SQLException e) {
			// TODO: handle exception
		}
	}
}
