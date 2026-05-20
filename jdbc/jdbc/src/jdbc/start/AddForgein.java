package jdbc.start;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.function.Predicate;

public class AddForgein {
	public static void main(String[] args) {
		Connection c=null;
		try {
			c=CreateConnection.getConnection();
			Statement s=c.createStatement();
			s.executeUpdate("alter table employee add project_id int ,add constraint "
					+ "fk_project_id foreign key (project_id) references project (project_id)");
			
			System.out.println("update successfullyyy");
			Predicate<T>
		}catch (SQLException e) {
			// TODO: handle exception
		}
	}
}
