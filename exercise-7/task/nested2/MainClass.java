package task.nested2;

public class MainClass {
	public static void main(String[] args) {
		Employee em=new Employee();
		Employee.ReportGenerated rp=em.new ReportGenerated();
		
		rp.displayDetails();
	}
}
