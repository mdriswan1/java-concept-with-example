package day8t.recordclass;

public class MainClass {
	public static void main(String[] args) {
		AccountRecord ac=new AccountRecord("86876","riswan","13-10-2002");
		AccountRecord ac1=new AccountRecord("86877","ussain","13-12-2002");
		System.out.println(ac);
		System.out.println(ac1);
		ac.displayDetails();
	}
}
