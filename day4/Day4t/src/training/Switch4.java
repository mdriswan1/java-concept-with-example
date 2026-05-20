package training;

public class Switch4 {
	public static void main(String[] args) {
		String prod="tv";
		int discount =switch(prod) {
			case "laptop":
				yield 10;
		
			case "tv":
				yield 15;
				
			case "mobile":
				yield 5;
				
			default :
				yield 0;
				
		};
		System.out.println(discount);
	}
}
