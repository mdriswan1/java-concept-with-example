package com.bank;

public class SavingAccount extends Account {
	private double minBalance=1000;

	public SavingAccount(String accountNo, String holderName, double balance, double minBalance) {
		super(accountNo, holderName, balance);
		this.minBalance = minBalance;
	}
	
}
