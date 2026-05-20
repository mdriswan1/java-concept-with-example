package taskday2;

public class ArraysSummary {
	public static void main(String[] args) {
		double[] sales = {56.7,23.8,65.2,30.3,48.6,32,82};
		
		System.out.println("third day sales "+sales[2]);//index is start from 0 thats why i gave 2
		System.out.println("total sales day "+sales.length);
		System.out.println("last sales "+ sales[sales.length-1]);
//		System.out.println(sales[7]); the output is exception Arrays out of bounds
		
		
	}
}
