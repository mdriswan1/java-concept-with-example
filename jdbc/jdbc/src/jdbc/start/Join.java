package jdbc.start;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Join {
	public static void main(String[] args) {
		Connection c=null;
		try {
			c=CreateConnection.getConnection();
			Statement st=c.createStatement();
			
			ResultSet rs=st.executeQuery("select e1.emp_name as employee_1 ,e2.emp_name as employee_2\r\n"
					+ ",e1.emp_id,e1.dept_id\r\n"
					+ " from employee e1 join employee e2\r\n"
					+ " on e1.dept_id=e2.dept_id\r\n"
					+ " where e1.emp_id <> e2.emp_id and e1.emp_id<e2.emp_id");
			while(rs.next()) {
				System.out.println("emp1 "+rs.getString("employee_1")+
						"emp 2 "+rs.getString("employee_2")+ "dept id "+rs.getInt("dept_id")+
						"emp_id "+rs.getInt("emp_id"));
			}
		}catch (SQLException e) {
			// TODO: handle exception
		}
	}
}
