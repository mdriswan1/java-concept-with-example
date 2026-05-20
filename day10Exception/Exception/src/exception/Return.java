package exception;

public class Return {
	public static void main(String[] args) {
		int result=method();
		System.out.println(result);
	}
	
	public static int method() {
		try {
			System.out.println("inside try");
			return 10/0;
		}catch (Exception e) {
			// TODO: handle exception
			System.out.println("inside catch");
			return 20;
		}finally {
			System.out.println("inside finally");
//			return 30; 
		}
		
		
	}
}
