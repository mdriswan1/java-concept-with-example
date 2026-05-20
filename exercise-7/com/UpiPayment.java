package com;

public class UpiPayment implements PaymentMode{

	@Override
	public void makePayment() {
		System.out.println("this is from upi payment");
	}

}
