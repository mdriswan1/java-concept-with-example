package day3task;

public class Temperatue {
	public static void main(String[] args) {
		double [] temp= {22.5,30.8,29.56,27.2,30,25.0,27.66};
		double avg=0;
		
		for(int i=0;i<temp.length;i++) {
			System.out.println(String.format("day "+i+ ": %s", temp[i]));
			avg+=temp[i];
		}
		System.out.println(String.format("averge : %.2f", avg/7));
	}

}
