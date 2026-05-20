package bank;

public interface CardVerification {
	int numDigits=16;
	public boolean verifyCard(String cardNumber);
	public void showCardType();
	
	
	static boolean isValidFormat(String cardNumber) {
		return cardNumber.matches("[0-9-]+");
	}
	
	default String maskCardNuber(String cardNumber) {
		String cleanNum=cleanCardNumber(cardNumber);
		String last4=cleanNum.substring(cleanNum.length()-4);
		return "xxx-xxx-xxx-"+last4;
	}
	
	
	private String cleanCardNumber(String cardNumber) {
		return cardNumber.replace("-", "");
	}
}
