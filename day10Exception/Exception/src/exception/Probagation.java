package exception;

public class Probagation {
	public static void main(String[] args) {
		try {
			
			m1();	
			System.out.println("hi");
		} catch (Exception e) {
			// TODO: handle exception
			System.out.println(e.getMessage());
		}
	}
	
	public static void m1() {
		
		m2();
		System.out.println("this is m1");
	}
	public static void m2() {
		
		m3();
		System.out.println("this is m2");
	}
	public static void m3() {
		
		m4();
		System.out.println("this is m3");
	}
	public static void m4() {
		
		System.out.println("this is m4");
		try {
		int a=10/0;
		throw new ArithmeticException("not divided by zero");
		}catch (ArithmeticException e) {
			// TODO: handle exception
			throw e;
		}
	}
}
