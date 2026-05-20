package task10;

import java.io.FileReader;
import java.io.IOException;

public class ReadFeedback {
	public static void main(String[] args) {
		try (FileReader fr=new FileReader("Picture/report.txt")){
			int x=0;
			int count=0;
			while((x=fr.read())!=-1) {
				System.out.println((char)x);
				count++;
			}
			System.out.println("total character "+count);
		}catch (IOException e) {
			// TODO: handle exception
		}
	}
}
