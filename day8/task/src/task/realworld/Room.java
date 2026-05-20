package task.realworld;

public class Room {
	private int roomno;
	private String type;
	private boolean status;
	public int getRoomno() {
		return roomno;
	}
	public void setRoomno(int roomno) {
		this.roomno = roomno;
	}
	public String getType() {
		return type;
	}
	public void setType(String type) {
		this.type = type;
	}
	public boolean isStatus() {
		return status;
	}
	public void setStatus(boolean status) {
		this.status = status;
	}
	@Override
	public String toString() {
		return "Room [roomno=" + roomno + ", type=" + type + ", status=" + status + "]";
	}
	public Room(int roomno, String type, boolean status) {
		super();
		this.roomno = roomno;
		this.type = type;
		this.status = status;
	}
	
	
}
