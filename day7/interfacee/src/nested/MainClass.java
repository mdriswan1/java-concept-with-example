package nested;

//import nested.NonstaticInnerClass.Branch;  

public class MainClass {
	public static void main(String[] args) {
		StaticNestedClass.Branch Chennaibranch=new StaticNestedClass.Branch("ch02", "chennai");
		Chennaibranch.displayDetails();
		
		NonstaticInnerClass chn1=new NonstaticInnerClass();
		NonstaticInnerClass.Branch chennai=chn1.new Branch("che83", "chennai");
		chennai.displayDetails();
		System.out.println("--------------------------");
		LocalInnerClass lc=new LocalInnerClass();
		lc.loanService("riswan", 10000);
		
		
		System.out.println("-------------------------");
		
		
		
		
	}
}
