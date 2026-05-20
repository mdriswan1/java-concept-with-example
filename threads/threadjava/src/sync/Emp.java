package sync;

public class Emp {
	private static Emp emp;
	private Emp() {
		
	}
	
	public synchronized static Emp getInstance() {
		if(emp==null) {
			System.out.println("object craeted");
			return emp =new Emp();
		}
		System.out.println("already object created");
		return emp;
	}
}
