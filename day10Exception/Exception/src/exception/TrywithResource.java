package exception;
import java.util.*;
public class TrywithResource {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		try(sc){
			System.out.println(sc.nextInt());
		}catch (InputMismatchException e) {
			// TODO: ha
			e.printStackTrace();
			System.out.println(sc.next());
		}catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
			
		}
		
	}
}
