package task.realworld;

public class HotelConfig {
	
	private static HotelConfig instance; 
	
	private String name;
	private String city;
	
	
	public static HotelConfig getInstance(String name,String city) {
		if(instance==null) {
			return instance=new HotelConfig(name, city);
		}
		System.out.println("already object created");
		return instance;
	}
	
	
	private HotelConfig(String name,String city) {
		this.city=city;
		this.name=name;
	}
	
	
	public void showDetails(Hotel hotel,Reservation res) {
		System.out.println("hotel name :"+name);
		System.out.println("hotel city :"+city);
		
		System.out.println("-------------------------");
		System.out.println(" room detailsss");
		
		for(Room rooms:hotel.getRooms()) {
			System.out.println(rooms);
			
		}
		
		System.out.println(res);
	}
}
