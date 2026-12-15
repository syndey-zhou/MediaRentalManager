package mediaRentalManager;

public class Media implements Comparable<Media> {
	private String title;
	private int numCopies;
	
	public Media (String title, int numCopies) {
		this.title = title;
		this.numCopies = numCopies;
	}
	
	public void addCopies(int num) {
		numCopies += num;
	}
	
	public String getTitle() {
		return title;
	}
	
	public int getNumCopies() {
		return numCopies;
	}
	
	public String toString() {
		return "Title: " + title + ", Copies Available: " + numCopies;
	}
	
	public int compareTo(Media other) {
		return this.title.compareTo(other.title);
	}
}
