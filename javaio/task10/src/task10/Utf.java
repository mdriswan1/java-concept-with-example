package task10;

import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.OutputStreamWriter;

public class Utf {
	public static void main(String[] args) {
		try(OutputStreamWriter ous=new OutputStreamWriter(new FileOutputStream("Picture/utfs.txt"),"UTF-8")
				;FileReader f1=new FileReader("Picture/utf.txt")){
			ous.write("உண்மை செய்திகள் உடனுக்குடன். தமிழகம் ");
			ous.write("やさしいことばニュース」は、日本に住んでいる外国人の皆さんや、子どもたちに、できるだけやさしい日本語でニュースを伝えるサイトです");
			ous.flush();
			while(f1.read()!=-1) {
				System.out.print((char)f1.read());
			}
			System.out.println("hai");
			
		}catch (IOException e) {
			System.out.println(e.getMessage());
			// TODO: handle exception
		}
	}
}
