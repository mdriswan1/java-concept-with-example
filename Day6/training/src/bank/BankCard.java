package bank;

public abstract class BankCard {
	protected String CardNO;
	protected String cardHolder;
	protected String bankName;
	public BankCard(String cardNO, String cardHolder, String bankName) {
		super();
		CardNO = cardNO;
		this.cardHolder = cardHolder;
		this.bankName = bankName;
	}
	
	public void showCardDetail() {
		System.out.println("bank :" +bankName);
		System.out.println("Card Holder :"+cardHolder);
		System.out.println("card Number :"+CardNO);
	}
	
	public abstract void makePayment(double amount);

	boolean isValidFormat(String cardNumber) {
		// TODO Auto-generated method stub
		return false;
	}
}
