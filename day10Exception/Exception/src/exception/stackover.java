package exception;

public class stackover {
	public static void main(String[] args) {
		System.out.println("hi");
		method();
		System.out.println("end");
	}
	
	public static void method() {
		method();
	}
}
