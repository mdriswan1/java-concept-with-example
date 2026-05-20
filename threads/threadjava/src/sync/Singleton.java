package sync;

class Singletons extends Thread {
	@Override
	public void run() {
		Emp emp= Emp.getInstance();
		System.out.println(emp.hashCode());
		
	}
}

public class Singleton{
	public static void main(String[] args) {
		Singletons s1=new Singletons();
		Singletons s2=new Singletons();
		s1.start();
		s2.start();
	}
}
