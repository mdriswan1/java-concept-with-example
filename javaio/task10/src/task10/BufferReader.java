package task10;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class BufferReader {
	public static void main(String[] args) {
		try(FileReader file =new FileReader("Picture/large.txt");
				BufferedReader bf=new BufferedReader(file)){
			int count=1;
			while(bf.read()!=-1) {
				System.out.println(count++ +" "+bf.readLine());
			}
			
		}catch (IOException e) {
			// TODO: handle exception
			System.out.println(e.getMessage()) ;
		}
		
	}
}
