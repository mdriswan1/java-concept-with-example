package task10;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;
public class BufferWriterr {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		try(FileWriter file =new FileWriter("Picture/large.txt",true);
				BufferedWriter bf=new BufferedWriter(file)){
			bf.append(sc.next());
			bf.flush();
			System.out.println("task logged successfully");
		}catch (IOException e) {
			// TODO: handle exception
			System.out.println(e.getMessage()) ;
		}
	}
}
