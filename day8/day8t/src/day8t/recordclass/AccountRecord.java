package day8t.recordclass;

public record AccountRecord (String accountNumber,String accountHolderName,String dateOfBirth)implements Savings {
		public AccountRecord{
			if(accountNumber==null || accountNumber.isBlank()) {
				throw new IllegalArgumentException("Account number cannot be null or empty");
			}
		}
		
		public void displayDetails() {
			System.out.println(String.format("Account[%s-%s-%s]",accountNumber,accountHolderName,dateOfBirth));
		}
}
