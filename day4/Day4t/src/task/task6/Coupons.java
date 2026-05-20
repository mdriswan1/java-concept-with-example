package task.task6;

public class Coupons {
	private static String name="shopeasy";
	private String coupe_code;
	private int discount;
	public static String getName() {
		return name;
	}
	public static void setName(String name) {
		Coupons.name = name;
	}
	public String getCoupe_code() {
		return coupe_code;
	}
	public void setCoupe_code(String coupe_code) {
		this.coupe_code = coupe_code;
	}
	public int getDiscount() {
		return discount;
	}
	public void setDiscount(int discount) {
		this.discount = discount;
	}
	public Coupons(String coupe_code, int discount) {
		
		this.coupe_code = coupe_code;
		this.discount = discount;
	}
	public Coupons() {
		
	}
	@Override
	public String toString() {
		return "Coupons [coupe_code=" + coupe_code + ", discount=" + discount +", Shopname = "+name+"]";
	}
	
	
	
}
