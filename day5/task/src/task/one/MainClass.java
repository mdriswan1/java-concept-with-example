package task.one;

public class MainClass {
	public static void main(String[] args) {
		Employee e1=new Employee();
		e1.setEid(1);
		e1.setEname("riswan");
		e1.setSalary(-784274);
		EmployeeMangement em=new EmployeeMangement();
		em.displayEmp(e1);
	}
}
