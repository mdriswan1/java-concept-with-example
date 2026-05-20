package task.realworld;

import java.util.List;

public class Hotel {
	private List<Room> rooms;

	public Hotel(List<Room> rooms) {
		super();
		this.rooms = rooms;
	}

	public void addRooms(Room r) {
		this.rooms.add(r);
		System.out.println("room added");
	}

	public List<Room> getRooms() {
		return rooms;
	}

	public void setRooms(List<Room> rooms) {
		this.rooms = rooms;
	}
	
	
}
