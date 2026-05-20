package task.four;

public class MainClass {
	public static void main(String[] args) {
		Employee e1=new Employee();
		e1.setEid(1);
		e1.setName("riswan");
		e1.setSal(768675);
		
		Employee e2=new Employee();
		e2.setEid(2);
		e2.setName("ussan");
		e2.setSal(643888);
		
		
		
		if(e1.equals(e2)) {
			System.out.println("duplicate employee id found");
		}else {
			System.out.println("not a duplicate ");
		}
	}
}
