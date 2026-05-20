package jdbc.start;

import java.sql.Connection;
import java.sql.ParameterMetaData;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class ResultMetaDemo {
	public static void main(String[] args) {
		String sql="select * from employee where dept_id=? and salary =?";
		Connection c=null;
		try {
			c=CreateConnection.getConnection();
			PreparedStatement ps=c.prepareStatement(sql);
			ParameterMetaData pmeta=ps.getParameterMetaData();
			int paraCount =pmeta.getParameterCount();
			System.out.println("number of parameters: "+paraCount);
			
			//inspect each parameter
			
			for(int i=1;i<paraCount;i++) {      
				System.out.println(
						"parameter "+i+
						" |DB type = "+pmeta.getParameterClassName(paraCount)+     
						" |JDBC Type = "+pmeta.getParameterType(i)+
						"| Nullable = "+
						(pmeta.isNullable(i)==ParameterMetaData.parameterNullable)
						
						);
			}
			
		}catch (SQLException e) {
			e.printStackTrace();
			// TODO: handle exception
		}
		
	}
}
