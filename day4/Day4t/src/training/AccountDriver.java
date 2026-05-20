package training;

public class AccountDriver {
	public static void main(String[] args) {
		Account a1=new Account();
		a1.setAccountHolderName("mohamed riswan");
		a1.setAccountno("67865664");
		a1.setBalance(5000);
		a1.processAccount(a1);
		
		Account a2=new Account(a1);
		a2.setBalance(2000);
		System.out.println(a2);
	}
}
