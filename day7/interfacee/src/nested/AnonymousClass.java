package nested;

public class AnonymousClass {
	private String bankName="global bank";
	
	
	public void loanService(String CustomerName,double amount) {
		
		new LoanProcess() {
			private double interestRate=8.5;
			
			
			  
			
			
			@Override
			public void processLoan() {
				
				System.out.println("Bank "+bankName);
				System.out.println("processing loan for "+CustomerName);
				System.out.println("interest rate"+interestRate);
				interestRate=4.5;
				
			}
		};
		
		
		
		
		
	}
}
