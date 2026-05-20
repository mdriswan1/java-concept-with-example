package UUID;
interface A{
	 default void run() {
		System.out.println("aaaa");
	}
}

interface B{
	default void run() {
		System.out.println("bbbb");
	}
}
public class Test implements A,B {
	public static void main(String[] args) {
		Test t=new Test();
		
		
	}
}
