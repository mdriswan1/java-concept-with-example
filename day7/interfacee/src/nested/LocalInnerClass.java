package nested;

public class LocalInnerClass {
	private String bankname="global bank";
	public void loanService(String customerName,double amount) {
		class LoanProcessor{
			private double intersetrate=8.5;
			public void processLoan() {
				System.out.println("bank "+bankname);
				System.out.println("processing loan for :"+customerName);
				System.out.println("interest rate "+intersetrate);
				double total =amount +(amount+intersetrate/10);
				System.out.println("total payable "+total);
			}
		}
		LoanProcessor processor=new LoanProcessor();
		processor.processLoan();
	}
}
