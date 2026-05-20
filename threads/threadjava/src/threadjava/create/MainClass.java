package threadjava.create;

public class MainClass {
	public static void main(String[] args) {
		MyThread m1=new MyThread();
		MyThread m2=new MyThread();
		MyThread m3=new MyThread();
		MyThread m4=new MyThread();
		
		m1.setPriority(Thread.MAX_PRIORITY);
		m2.setPriority(Thread.MIN_PRIORITY);
		m3.setPriority(3);
		

		m4.setPriority(7);
		m3.start();
		m4.start();
		m2.start();
		m1.start();
	}
}
