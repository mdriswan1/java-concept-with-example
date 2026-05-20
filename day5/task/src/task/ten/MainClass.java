package task.ten;

public class MainClass {
	public static void main(String[] args) {
		PermanentEmp pe=new PermanentEmp();
		pe.setBonus(200);
		pe.setEid(1);
		pe.setEname("ranga");
		pe.setSalary(87763);
		Contract ce=new Contract();
		ce.setEid(2);
		ce.setSalary(7753);
		ce.setYear(3);
		ce.setEname("ussain");
		
		Employee.generateReport(ce);
		System.out.println("============================");
		Employee.generateReport(pe);
	}
}
