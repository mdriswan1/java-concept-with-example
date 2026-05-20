package day3task;

public class BankAccount {
	private static String bank_name="kotak";
	final String ACCOUNT_TYPE="savings";
	public static void main(String[] args) {
		BankAccount b1=new BankAccount();
		BankAccount b2=new BankAccount();
		BankAccount b3=new BankAccount();
		
		
		System.out.println(b1.ACCOUNT_TYPE);
		System.out.println(b1.bank_name);
		System.out.println(b3.ACCOUNT_TYPE);
		System.out.println(b3.bank_name);
		System.out.println(b2.ACCOUNT_TYPE);
		System.out.println(b2.bank_name);
	}
}
