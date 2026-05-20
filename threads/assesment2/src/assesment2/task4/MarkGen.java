package assesment2.task4;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Arrays;

public class MarkGen {
	public static void main(String[] args) {
		File file=new  File("files");
		
	File[]	list=file.listFiles();
		for(int i=0;i<list.length;i++) {
			try(BufferedReader br=new BufferedReader(new FileReader(list[i]));
					BufferedWriter bw=new BufferedWriter(new FileWriter("files/summary.txt",true))){
				if(list[i].getName().contains(".txt")&&list[i].getName().contains("st")) {
				String s1=br.readLine();
				System.out.println(s1);
				String[] s2=br.readLine().split(",");
				int total=0;
				bw.write(s1);
				bw.newLine();
				for(int j=0;j<s2.length;j++) {
					int mark=Integer.parseInt(s2[j]);
					if(mark>100) {
						throw new InvalidTranscriptFormatException("invalid mark ");
						
					}
					total+=mark;
					
					
				}
				
				
				bw.write(total);
				bw.newLine();
				}
			} catch (FileNotFoundException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			} catch (InvalidTranscriptFormatException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}
}


