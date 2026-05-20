package nested;

public class NonstaticInnerClass {
	
	private static String bankName="global name";
	private String tagline="make your banking simple";
	
	
	public static void method1() {
		System.out.println("this is a static method");
	}
	public void method2() {
		System.out.println("this is non static method");
	}
	
	public class Branch{
		private String branchCode;
		private String branchAddress;
		public Branch(String branchCode, String branchAddress) {
			
			this.branchCode = branchCode;
			this.branchAddress = branchAddress;
		}
		
		
		
		public void displayDetails() {
			System.out.println("bank name "+bankName);
//			System.out.println("tagline "+tagline);
			System.out.println("branch code" +branchCode);

			System.out.println("branch Address "+branchAddress);
		}
	}
}
