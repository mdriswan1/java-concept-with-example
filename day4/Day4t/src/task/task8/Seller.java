package task.task8;

public class Seller {
	private int sellerid;
	private String name;
	private String email;
	private int rating;
	public int getSellerid() {
		return sellerid;
	}
	public void setSellerid(int sellerid) {
		this.sellerid = sellerid;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public int getRating() {
		return rating;
	}
	public void setRating(int rating) {
		if(rating >=0 &&rating <=5) {
			this.rating = rating;	
		}
	}
	public Seller(int sellerid, String name, String email, int rating) {
		this(sellerid, name);
		
		this.email = email;
		this.rating = rating;
	}
	public Seller(int sellerid,String name) {
		this.sellerid = sellerid;
		this.name = name;
	}
}
