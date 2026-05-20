package task;

public interface BonusEligibility {
	default double calculateBonus(double salary) {
		logCalculation();
		return 0.1*salary;
	}
	
	
	static void printBonusPolicy() {
		System.out.println("your are eligible for bonus after permanent employee");
	}
	
	private void logCalculation() {
		System.out.println("logging bonus calculation");
	}
}
