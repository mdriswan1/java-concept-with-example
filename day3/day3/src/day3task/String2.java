package day3task;

public class String2 {
	public static void main(String[] args) {
		String s1="mohamed";
		String s2=null;
		System.out.println(s1+s2);
		StringBuffer s=new StringBuffer("mohamed");
		StringBuffer s3=new StringBuffer();
		System.out.println(s.append(s3)); // in String null word is adding while using arthimatic operator
		//and if i use concat method it will show the null pointer exception
		//but in String buffer if try to append the null that not adding 
		
		
	}
}
