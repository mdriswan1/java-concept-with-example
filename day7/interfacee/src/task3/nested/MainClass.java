package task3.nested;

public class MainClass {
	public static void main(String[] args) {
		double amount =1000;
		double creditscore=750;
		
		new LoanValidator() {
			
			@Override
			public void validateLoan() {
				if(amount<1000000 && creditscore >650) {
					System.out.println("loan approved");
				}else {
					System.out.println("invalid loann");
				}
				
			}
		}.validateLoan(); ;
		
		
		
		
	}
	
}
