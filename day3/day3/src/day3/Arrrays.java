package day3;

import java.util.Arrays;

public class Arrrays {
	public static void main(String[] args) {
		int[][] arr=new int[3][];
		arr[0]=new int[3];
		arr[0][0]=12;
		arr[0][1]=2;
		arr[0][2]=8;
		arr[1]=new int[1];
		arr[1][0]=1;
		arr[2]=new int[2];
		arr[2][0]=12;
		arr[2][1]=24;
		
		System.out.println(Arrays.toString(arr[0]));
		System.out.println(Arrays.toString(arr[1]));
		System.out.println(Arrays.toString(arr[2]));
		
		
		
		String [] cars= {"benz","ferrari","bmw","rolls"};
		Arrays.sort(cars);
		System.out.println(Arrays.binarySearch(cars, "amg"));
		
	
		
		
	}
}
