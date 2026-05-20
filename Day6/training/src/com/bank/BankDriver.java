package com.bank;

public class BankDriver {
	public static void main(String[] args) {
		Account c1=new CurrentAccount("7898987893", "riswan",9765, 0);
		Account s1=new SavingAccount("9986643", "ussain faizal", 77889, 0);
		
		c1.showDetails();
		s1.showDetails();
		
	}
}
