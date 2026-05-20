

package single2;

public class MainClass {
	public static void main(String[] args) {
		DatabaseConnection db=DatabaseConnection.getInstanace();
		db.connect();
		DatabaseConnection db1=DatabaseConnection.getInstanace();
		System.out.println(db.hashCode());
		System.out.println(db.hashCode());
	}
}
