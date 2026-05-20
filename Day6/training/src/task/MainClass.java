package task;

public class MainClass {
	public static void main(String[] args) {
		EmployeeUtility ul=new EmployeeUtility();
		
		Employee e1=new PermanentEmployee("riswan",66554,1,12.5);
		Employee e2=new ContractEmployee("ussain", 67752, 3, 3.2);
		Employee e3=new Manager("mohamed riswan", 87673, 3, 10, 7656786);
		
		
		Employee[] emparr= {e1,e2,e3};
	}
}
