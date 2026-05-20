package bank;

public class DebitCard extends BankCard implements CardVerification,Craaaa{
	private double accountBalance;

	public DebitCard(String cardNO, String cardHolder, String bankName, double accountBalance) {
		super(cardNO, cardHolder, bankName);
		this.accountBalance = accountBalance;
	}
	
	@Override
	public void makePayment(double amount) {
		// TODO Auto-generated method stub
		if(amount<=accountBalance) {
			accountBalance-=amount;
			System.out.println("debit crad payment successful");
		}else {
			System.out.println("insufficient balance");
		}
		
	}

	@Override
	public boolean verifyCard(String cardNumber) {
		
		System.out.println("verfiying debit card");
		if(cardNumber.replace("-", "").length()!=numDigits) {
			System.out.println("invalid card number");
			return false;
		}
		return cardNumber.startsWith("4");
	}

	
	public void showCardType() {
		System.out.println("this is debit card");
		
	}

	@Override
	public String maskCardNuber(String cardNumber) {
		// TODO Auto-generated method stub
		return CardVerification.super.maskCardNuber(cardNumber);
	}

	
	@Override
	static boolean isValidFormat(String cardNumber) {
		return cardNumber.matches("[0-9-]+");
	}
	
	
	
}
