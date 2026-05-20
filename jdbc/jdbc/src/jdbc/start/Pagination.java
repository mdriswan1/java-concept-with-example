package jdbc.start;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Pagination {
	static final String sql="""
			select emp_id,emp_name
			from employee
			order by emp_id
			limit ? offset ?
			""";
	public static void main(String[] args) {
		int rowsPerPage = 2;
		try (Connection conn = CreateConnection.getConnection()) {
			int totalRRows = getTotalPage(conn);
			
			int numberOffPages = (totalRRows / rowsPerPage) + 1;
			System.out.println("total page "+numberOffPages);
			for (int i = 1; i <= numberOffPages; i++) {
				showData(conn, i, rowsPerPage);
			}

		} catch (SQLException e) {
			e.getMessage();
			e.printStackTrace();
			// TODO: handle exception
		}
	}
	

	private static int getTotalPage(Connection con) {
		int totalRows = 0;
		try (Statement st = con.createStatement()) {
			String sql="select count(*) as count from employee";
			ResultSet rs = st.executeQuery(sql);
			while (rs.next()) {
				totalRows = rs.getInt("count");
			}
			System.out.println("totals rows : " + totalRows);
		} catch (SQLException e) {
			// TODO: handle exception
			e.getMessage();
		}
		return totalRows;
	}

	private static void showData(Connection con,int pageNumber,int rowPerPage) 	throws SQLException{
			int offset=(pageNumber-1)*rowPerPage;
			
			try(PreparedStatement ps=con.prepareStatement(sql)){
				ps.setInt(1, rowPerPage);
				ps.setInt(2, offset);
				ResultSet rs=ps.executeQuery();
				System.out.println("\n--page "+pageNumber+" ---");
				while(rs.next()) {
					System.out.println(
							rs.getInt("emp_id")+" "+
								rs.getString("emp_name")
							);
					
				}
				
			}
			
			
		}
	}
