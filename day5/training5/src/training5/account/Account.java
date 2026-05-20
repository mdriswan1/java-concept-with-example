package training5.account;

import java.util.Objects;

public  sealed class Account permits SavingAccount,CurrentAccount{
	private String account_no;
	private String name;
	private double balance;
	public Account(String account_no, String name, double balance) {
		super();
		this.account_no = account_no;
		this.name = name;
		this.balance = balance;
	}
	
	public Account() {
		
	}
	public String getAccount_no() {
		return account_no;
	}
	public void setAccount_no(String account_no) {
		this.account_no = account_no;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public double getBalance() {
		return balance;
	}
	public void setBalance(double balance) {
		this.balance = balance;
	}
//	@Override
//	public int hashCode() {
//		return Objects.hash(account_no, balance, name);
//	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Account other = (Account) obj;
		return Objects.equals(account_no, other.account_no)
				&& Double.doubleToLongBits(balance) == Double.doubleToLongBits(other.balance)
				&& Objects.equals(name, other.name);
	}
	@Override
	public String toString() {
		return "Account [account_no=" + account_no + ", name=" + name + ", balance=" + balance + "]";
	}
	
}
