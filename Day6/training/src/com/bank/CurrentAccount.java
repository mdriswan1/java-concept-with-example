package com.bank;

public class CurrentAccount extends Account {
	private double transactionLimit=300000;

	public CurrentAccount(String accountNo, String holderName, double balance, double transactionLimit) {
		super(accountNo, holderName, balance);
		this.transactionLimit = transactionLimit;
	}
	
}
