package task.nine;

public class MainClass {
	public static void main(String[] args) {
		Department d1=new Department();
		d1.setDeptid(1);
		d1.setDeptName("it");
		
		
		Department d2=new Department();
		d2.setDeptid(2);
		d2.setDeptName("account");
		
		
		if(d1.equals(d2)) {
			System.out.println("duplicate");
		}else {
			System.out.println("not a duplicate");
		}
	}
}
