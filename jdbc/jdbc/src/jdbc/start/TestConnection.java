package jdbc.start;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class TestConnection {

	public static void main(String[] args) {
		
		
			List<EmployeeDto> emplist=	getResultSet();
			System.out.println(emplist.toString());
		
	}
	
	public static List<EmployeeDto> getResultSet() {
		Connection con = null;
		PreparedStatement ps =null;
		try {
			con = CreateConnection.getConnection();
			String sql3="select * from employee where dept_id=3";
			String sql = "select * from employee where dept_id=? and salary > ?";
			String sql2="select emp_name,emp_id from employee where dept_id=? and salary > ?";
			String createTable="craete table project (project_id int generated always as identity primark key,project_name varchar(100)";
			Statement std=null;
//			ps = con.prepareStatement(sql);
//			ps.setInt(1, 2);
//			ps.setDouble(2, 30000);
			std=con.createStatement();
			
			
			
			
			
//			
			
			ResultSet rs =std.executeQuery();
			EmployeeDto edto=null;
//			while(rs.next()) {
//				System.out.println(rs.getString(1)+  " "+rs.getInt(2));
//				
//			}
			List<EmployeeDto> emplist=new ArrayList<EmployeeDto>();
			
			while (rs.next()) {
				edto=new EmployeeDto(rs.getInt("emp_id"), rs.getString("emp_name"),rs.getDouble("salary") ,rs.getInt("dept_id"),rs.getString("email"), rs.getString("phone"));
				emplist.add(edto);
			}
//			
			return emplist;
//			return null;
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return null;
		} finally {
			CreateConnection.closeConnection(con);
			CreateConnection.closeStatement(ps);
		
			
		}
	}
}
