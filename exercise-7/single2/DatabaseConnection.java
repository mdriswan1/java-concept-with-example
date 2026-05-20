package single2;

public class DatabaseConnection {
	static DatabaseConnection dbc;
	
	public static DatabaseConnection getInstanace() {
		if(dbc==null) {
			return dbc=new DatabaseConnection();
		}
		System.out.println("object already present");
		return dbc;
	}
	
	
	private DatabaseConnection() {
		
	}
	public void connect() {
		System.out.println("connection succesfully");
	}
	
	
}
