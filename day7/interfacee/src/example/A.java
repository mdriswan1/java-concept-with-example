package example;

public class A {
	public static int a=10;
	int b;
	
	
	public A(int b) {
		
		this.b = b;
	}
	public void display() {
		System.out.println("hi this is display method");
	}
	public static void main(String[] args) {
		System.out.println(a);
		
		A me=new A(10);
	}
}
