package mediaRentalManager;

public class Movie extends Media {
	private String rating;
	
	public Movie (String title, int numCopies, String rating) {
		super(title, numCopies);
		this.rating = rating;
	}
	
	public String getRating() {
		return rating;
	}
	
	public String toString() {
		return super.toString() + ", Rating: " + rating;
	}
	
}
