package exception;

public class Myresource implements AutoCloseable{
	public void method1() {
		System.out.println("hi this is mehtod");
	}

	@Override
	public void close() throws Exception {
		System.out.println("this is close method");
		String muclose=null;
		System.out.println(muclose.length());
	}
	
	
}
