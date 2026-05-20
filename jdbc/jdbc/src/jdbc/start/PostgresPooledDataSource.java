package jdbc.start;

import javax.sql.DataSource;

import org.postgresql.ds.PGPoolingDataSource;

public class PostgresPooledDataSource {
	private static PGPoolingDataSource dataSource;
	static {
		
		dataSource=new PGPoolingDataSource();
		dataSource.setServerNames(new String[] {"localhost"});
		dataSource.setPortNumbers(new int[] {5432} );
		dataSource.setDatabaseName("riswann");
		dataSource.setUser("postgres");
		dataSource.setPassword("postgres");
		
		dataSource.setMaxConnections(10);
		dataSource.setInitialConnections(5);
		
	}
	
	public static DataSource getDataSource() {
		return dataSource;
	}
}
