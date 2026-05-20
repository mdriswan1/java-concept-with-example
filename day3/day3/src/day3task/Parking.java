package day3task;
import java.util.*;
public class Parking {
	static Scanner sc=new Scanner(System.in);
	public static void main(String[] args) {
		System.out.println("enter the vehicle type");
		String type=sc.next();
		switch (type) {
		case "car": {
			System.out.println("charge ="+ 50);
			break;
		}
		case "bike":{
			System.out.println("charge ="+20);
			break;
		}
		case "truck":{
			System.out.println("charge ="+100);
			break;
		}
		default:
			throw new IllegalArgumentException("Unexpected value: " + type);
		}
	}
}
