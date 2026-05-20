package bank;

public class MainClass {
	public static void main(String[] args) {
		DebitCard d1=new DebitCard("776656543", "riswan", "kotak mahandira", 78990);
		CreditCard c1=new CreditCard("896533478", "riswan", "kotak mahindra", 100000, 35000);
		
		
		
		d1.verifyCard("7543466879");
		
		
	} 
}
