package com.bank;

public class Account implements Banking {
	private String AccountNo;
	private String holderName;
	private double balance;
	public Account(String accountNo, String holderName, double balance) {
		
		AccountNo = accountNo;
		this.holderName = holderName;
		this.balance = balance;
	}
	public String getAccountNo() {
		return AccountNo;
	}
	public void setAccountNo(String accountNo) {
		AccountNo = accountNo;
	}
	public String getHolderName() {
		return holderName;
	}
	public void setHolderName(String holderName) {
		this.holderName = holderName;
	}
	public double getBalance() {
		return balance;
	}
	public void setBalance(double balance) {
		this.balance = balance;
	}
	@Override
	public void showDetails() {
		System.out.println("Account holder name :"+this.holderName);
		System.out.println("Account Number :"+this.AccountNo);
		System.out.println("Account Balance :"+this.balance);
		
	}
	
	
}
