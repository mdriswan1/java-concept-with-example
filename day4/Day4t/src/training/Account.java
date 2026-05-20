package training;

public class Account {
	private String accountno;
	private String accountHolderName;
	private double balance;
	
	public Account() {
		super();
	}
	public Account(String accountno, String accountHolderName, double balance) {
		super();
		this.accountno = accountno;
		this.accountHolderName = accountHolderName;
		this.balance = balance;
	}
	public String getAccountno() {
		return accountno;
	}
	public void setAccountno(String accountno) {
		this.accountno = accountno;
	}
	public String getAccountHolderName() {
		return accountHolderName;
	}
	public void setAccountHolderName(String accountHolderName) {
		this.accountHolderName = accountHolderName;
	}
	public double getBalance() {
		return balance;
	}
	public void setBalance(double balance) {
		this.balance = balance;
	}
	public void processAccount(Account a) {
		System.out.println("Account holder name :"+a.accountHolderName);
		System.out.println("Account no :"+a.accountno);
		System.out.println("balance "+a.balance);
	}
	public Account(Account account) {
		this.accountHolderName=account.accountHolderName;
		this.accountno=account.accountno;
		this.balance=account.balance;
	}
	public static void main(String[] args) {
		
		
	}
	
	
}
