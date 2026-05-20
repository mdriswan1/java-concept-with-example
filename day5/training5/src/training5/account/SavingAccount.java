package training5.account;

public final class SavingAccount extends Account {
	private double min_bal;

	public double getMin_bal() {
		return min_bal;
	}

	public void setMin_bal(double min_bal) {
		this.min_bal = min_bal;
	}

	public SavingAccount(String account_no, String name, double balance, double min_bal) {
		super(account_no, name, balance);
		this.min_bal = min_bal;
	}
	@Override
	public void setBalance(double balance) {
		 
	}
}
