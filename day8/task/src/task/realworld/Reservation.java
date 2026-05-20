package task.realworld;

public class Reservation {
	private String guestName;
	private String roomTyoe;
	private String duration;
	private double totalCost;
	private Room room;
	
	
	
	
	

	


	@Override
	public String toString() {
		return "Reservation [guestName=" + guestName + ", roomTyoe=" + roomTyoe + ", duration=" + duration
				+ ", totalCost=" + totalCost + ", room=" + room + "]";
	}









	public Reservation(BuildRes build, Room room) {
		if(room.isStatus()) {
		this.guestName =build. guestName;
		this.roomTyoe =build. roomTyoe;
		this.duration = build.duration;
		this.totalCost =build. totalCost;
		room.setStatus(false);
		}else {
			System.out.println("room is not available");
		}
	}









	public static class BuildRes{
		private String guestName;
		private String roomTyoe;
		private String duration;
		private double totalCost;
		public BuildRes(String guestName) {
			super();
			this.guestName = guestName;
		}
		
		
		public BuildRes guestName(String name) {
			this.guestName=name;
			return this;
		}
		public BuildRes roomType(String roomType) {
			this.roomTyoe=roomType;
			return this;
		}
		
		
		public BuildRes duration(String duration) {
			this.duration=duration;
			return this;
		}
		
		public BuildRes totalCost(double totalCost) {
			this.totalCost=totalCost;
			return this;
		}
		
		public Reservation build(Room room) {
			return new Reservation(this,room);
		}
	}
}
