package sync;

 class  BankAccount{
	
	double balance;
	
	
	public void checkBalance() {
		System.out.println("balance "+balance);
	}
	
	
	
	
	


	public BankAccount(double balance) {
		super();
		this.balance = balance; 
	}







	public synchronized void withdraw(double amount) {
		checkBalance();
		if(balance -amount>=0) {
			balance=balance-amount;
			System.out.println("the balance is "+balance);
		}else {
			System.out.println("cannot withdrw not enough balance");
		}
	}
}

class ATM extends Thread{
 
	BankAccount acc;
	public ATM(BankAccount acc) {
		this.acc = acc;
	}
	
	@Override
	public void run() {
		acc.withdraw(3000);
		
	}
	
}


public class NonSync {
	public static void main(String[] args) {
		BankAccount acc=new BankAccount(10000);
		ATM a1=new ATM(acc);
		ATM a2=new ATM(acc);
		a1.start();
		a2.start();
	}
}
