package exception;
import java.util.*;
public class Finallydemo {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String str=sc.next();
		
		
		try {
			if("null".equalsIgnoreCase(str)) {
				str=null;
			}
			
			System.out.println(str.length());
			System.out.println(str.charAt(str.length()));
		}catch (StringIndexOutOfBoundsException e) {
			System.out.println("String  index is not found");
		}catch (NullPointerException e) {
			System.out.println("the String is null");
		}
		finally {
			System.out.println("value of str is"+str);
			sc.close();
		}
	}
}
