package assesment.inventory;

public class Check {
	public static void main(String[] args) {
		QuantityCheck ch=new QuantityCheck();
		try {
			System.out.println(ch.checkQuantity());
		}catch (InvalidQualityException e) {
			System.out.println(e.getMessage());
		}
	}
}
