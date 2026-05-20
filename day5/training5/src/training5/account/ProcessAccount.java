package training5.account;

public class ProcessAccount {
	
	public void disPlayAcccountInfo(Account account) {
		System.out.println("Account no:"+account.getAccount_no());
		System.out.println("Account holder name "+account.getName());
		System.out.println("Account balance "+account.getBalance());
	}
	
	public void withdraw(Account act,double amount) {
		if(amount>0 && act.getBalance()<amount) {
			act.setBalance(act.getBalance()-amount);
			System.out.println("balance after withdraw is "+act.getBalance());
		}
	}
	
	public void deposite(Account act,double amount) {
		if(amount>0) {
			act.setBalance(act.getBalance()+amount);
			System.out.println("amount deposited "+act.getBalance()
			);
		}
	}
}
