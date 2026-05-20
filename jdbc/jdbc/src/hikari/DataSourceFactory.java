package hikari;

import javax.sql.DataSource;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

public class DataSourceFactory {
	private static HikariDataSource dataSource;
	
	static {
		HikariConfig config=new HikariConfig();
		config.setJdbcUrl("jdbc:postgresql://localhost:5432/riswann");
		config.setUsername("postgres");
		config.setPassword("postgres");
		
		config.setMaximumPoolSize(10);
		config.setMinimumIdle(5);
		
		config.setConnectionTimeout(20000);
		config.setIdleTimeout(6000000);
		config.setMaxLifetime(10000000);
		
		config.setPoolName("riswan-hikari");
		config.setDataSourceJNDI("hikari");
		
		dataSource=new HikariDataSource(config);
	}
	
	public static DataSource getDataSource() {
		return dataSource;
	}
}
