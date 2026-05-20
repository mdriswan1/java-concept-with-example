package assesment.inventory;

import java.util.Arrays;

public class QuantityCheck {
	public  int[] checkQuantity() throws InvalidQualityException {
		String [] quantity= {"2","4","39","56","25","76","32"};
		int[] quantitys=new int[quantity.length];
		for(int i=0;i<quantity.length;i++) {
			if(quantity[i].toLowerCase().contains("d")) {
				throw new InvalidQualityException("not valid quantity");
			}else {
				quantitys[i]=Integer.parseInt(quantity[i]);
				
			}
			
		}
		Arrays.sort(quantitys);
		System.out.println("sorted quanitites"+Arrays.toString(quantitys));
		return quantitys;
	}
	
	public static boolean check(String s) {
		for(int i=0;i<s.length();i++) {
			s.toLowerCase();
			if(s.charAt(i)>='a' && s.charAt(i)<='z') {
				return false;
			}
			
		}
		return true;	
	}
}
