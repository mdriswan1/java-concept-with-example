package bank;

public interface Craaaa {
	default String maskCardNuber(String cardNumber) {
		System.out.println("hcugugsdhfujsdp");
		String cleanNum=cardNumber.replace("-", "");
		String last4=cleanNum.substring(cleanNum.length()-4);
		return "xxx-xxx-xxx-"+last4;
	}
	
	
	
}
