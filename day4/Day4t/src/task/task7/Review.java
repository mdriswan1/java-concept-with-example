package task.task7;

public class Review {
	private int reviewid;
	private int rating;
	private String commands;
	private String reviewername;
	public int getReviewid() {
		return reviewid;
	}
	public void setReviewid(int reviewid) {
		this.reviewid = reviewid;
	}
	public int getRating() {
		return rating;
	}
	public void setRating(int rating) {
		this.rating = rating;
	}
	public String getCommands() {
		return commands;
	}
	public void setCommands(String commands) {
		this.commands = commands;
	}
	public String getReviewername() {
		return reviewername;
	}
	public void setReviewername(String reviewername) {
		this.reviewername = reviewername;
	}
	public Review(int reviewid, int rating, String commands, String reviewername) {
	
		this.reviewid = reviewid;
		this.rating = rating;
		this.commands = commands;
		this.reviewername = reviewername;
	}
	
	
}
