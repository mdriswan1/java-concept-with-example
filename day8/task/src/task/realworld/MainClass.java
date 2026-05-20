package task.realworld;

import java.util.ArrayList;

public class MainClass {
	public static void main(String[] args) {
		HotelConfig h1= HotelConfig.getInstance("leela palace", "chennai");
		
		Room r1=new Room(1, "double", true);
		Room r2=new Room(2, "single", true);
		
		Hotel h=new Hotel(new ArrayList<Room>());
		
		h.addRooms(r2);
		h.addRooms(r1);
		
		
		Reservation rs=new Reservation.BuildRes("riswan").roomType("double").duration("2 hours").totalCost(2000).build(r1);
		
		
		h1.showDetails(h, rs);
	}
	
	
	
}
