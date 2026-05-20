package formatter;

import java.util.Formatter;

public class FormatteData {
	public static void main(String[] args) {
		int age=25;
		double salary=5000.700;
		System.out.format("Age : %d, salary :%.2f\n\n", age,salary);
		StringBuilder sb=new StringBuilder();
		Formatter formatter=new Formatter(sb);
		
		int id=101;
		String name="Arun";
		double marks=87.88;
		formatter.format("ID :%d\n", id);
		formatter.format("Name :%s\n", name);
		formatter.format("marks: %.2f\n",marks);
		System.out.println(sb.toString());
		formatter.close();
		
	}
}
