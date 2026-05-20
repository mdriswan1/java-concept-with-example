package day3;

public class staticv {
	static int totalcount;
	int count;
	
	public staticv() {
		count++;
		totalcount++;
	}

	public static void main(String[] args) {
		staticv s1=new staticv();
		staticv s2=new staticv();
		staticv s3=new staticv();
		
		System.out.println(s1.count);
		System.out.println(s2.count);
		System.out.println(s3.count);
		
		System.out.println(s1.totalcount);
		System.out.println(s1.totalcount);
		System.out.println(s1.totalcount);
		
	}
}
