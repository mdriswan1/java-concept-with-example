package functionalprog.basic;import java.rmi.server.Operation;

public class NumericOperation {
	int calculate(int a,int b,functionalprog.basic.Operation op) {
		return op.perform(a, b);
	}
//	public int addNumber(int a,int b) {
//		return a+b;
//	}
//	
//	public int multiply(int a,int b) {
//		return a*b;
//	}

	public static void main(String[] args) {
		NumericOperation n=new NumericOperation();
		int result=n.calculate(10, 34,(a,b)->a+b);
		System.out.println(result);
		
		int result2=n.calculate(10, 34,(a,b)->a*b);
		System.out.println(result2);
		
	}
}
