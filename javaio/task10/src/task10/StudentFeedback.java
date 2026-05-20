package task10;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;
public class StudentFeedback {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String feetback=sc.next();
		try (FileWriter fw=new  FileWriter("Picture/report.txt")){
			fw.write(feetback);
			
			fw.append("sumbitted ");
			fw.flush();
			System.out.println("file created");
		}catch (IOException e) {
			// TODO: handle exception
			System.out.println(e.getMessage());
		}
	}
}
