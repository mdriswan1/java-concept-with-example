package bank;

public class CardIssuingSystem {
	public void applyCard(String cardType) {
		System.out.println("customer requested for :"+cardType+ "card");
		BankCard card= CardFactory.getCard(cardType);
		if(card!=null) {
			card.issueCard();
		}else {
			System.out.println("sorry ,this card type is not available");
		}
	}
}
