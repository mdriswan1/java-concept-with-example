package bank;

public class CreditCard  extends BankCard{
	private double creditLimit;
	private double amountUsed;
	public CreditCard(String cardNO, String cardHolder, String bankName, double creditLimit, double amountUsed) {
		super(cardNO, cardHolder, bankName);
		this.creditLimit = creditLimit;
		this.amountUsed = amountUsed;
	}
	
	
	
	@Override
	public void makePayment(double amount) {
		// TODO Auto-generated method stub
		if(amountUsed +amount<=creditLimit) {
			amountUsed+=amount;
			System.out.println("credit card payment");
		}else {
			System.out.println("credit limit exceded");
		}
	}
}
