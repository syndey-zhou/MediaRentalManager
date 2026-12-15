package mediaRentalManager;

import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.SynchronousQueue;

public class MediaRentalManager implements MediaRentalManagerInt {
	ArrayList<Media> media = new ArrayList<>();
	ArrayList<Customer> customers = new ArrayList<>();
	private int planLimit;
	
	/*
	 * Constructor for the MediaRentalManager Class. Initializes the planLimit
	 * to 2.
	 * Parameters: None
	 */
	public MediaRentalManager() {
		this.planLimit = 2;
	}
	
	/*
	 * Creates and adds a new customer to the customers ArrayList.
	 * Parameters: String name, String address, String plan
	 */
	@Override
	public void addCustomer(String name, String address, String plan) {
		customers.add(new Customer(name, address, plan));
		
	}

	/*
	 * Creates and adds a new movie to the media ArrayList.
	 * Parameters: String title, int copiesAvailable, String rating
	 */
	@Override
	public void addMovie(String title, int copiesAvailable, String rating) {
		media.add(new Movie(title, copiesAvailable, rating));
		
	}
	
	/*
	 * Creates and adds a new song album to the media ArrayList.
	 * Parameters: String title, int copiesAvailable, String rating
	 */
	@Override
	public void addAlbum(String title, int copiesAvailable, String artist, String songs) {
		media.add(new MusicAlbum(title, copiesAvailable, artist, songs));
		
	}

	/*
	 * Sets the planLimit to the parameters value
	 * Parameters: int value
	 */
	@Override
	public void setLimitedPlanLimit(int value) {
		this.planLimit = value;
	}

	/*
	 * Returns a String representation of all customers information.
	 * Parameters: None
	 */
	@Override
	public String getAllCustomersInfo() {
		Collections.sort(customers);
		String str = "";
		for (Customer s: customers) {
			str += s.toString() + "\n";
		}
		return "***** Customers' Information *****\n" + str;
	}

	/*
	 * Returns a String representation of all media information.
	 * Parameters: None
	 */
	@Override
	public String getAllMediaInfo() {
		Collections.sort(media);
		String str = "";
		for (Media s: media) {
			str += s.toString() + "\n";
		}
		return "***** Media Information *****\n" + str;
	}

	/*
	 * Adds a piece of media to the customer's queue based off of the 
	 * media title and customer name.
	 * Parameters: String customerName, String mediaTitle
	 */
	@Override
	public boolean addToQueue(String customerName, String mediaTitle) {
		Customer cust = findCustomer(customerName);
		Media med = findMedia(mediaTitle);
		
		if (cust == null || med == null) {
			return false;
		} 
		
		return cust.addToQueue(med);
	}

	/*
	 * Removes a piece of media from the customer's queue based off of
	 * the media title and customer name.
	 * Parameters: String customerName, String mediaTitle
	 */
	@Override
	public boolean removeFromQueue(String customerName, String mediaTitle) {
		Customer cust = findCustomer(customerName);
		
		if (cust == null) {
			return false;
		}
		
		return cust.removeFromQueue(mediaTitle);
	}

	/*
	 * Moves media from each customers queues to their rented ArrayLists as
	 * long as their plan allows it. Goes in alphabetical order of
	 * customers.
	 * Parameters: None
	 */
	@Override
	public String processRequests() {
		String process = "";
		Collections.sort(customers);

		for (Customer c: customers) {
			ArrayList<String> queue = c.getQueue();
			for (String q: queue) {
				if (c.canProcess(planLimit)) {
					Media m = findMedia(q);
					if (m.getNumCopies() > 0) {
						c.processOne(q, planLimit);
						process += "Sending " + q + " to " + c.getName() + "\n";
						m.addCopies(-1);
					} 
				}
			}
		}
		
		return process;
	}

	/*
	 * Removes a piece of media from a customer's rented ArrayList and 
	 * updates the media's number of copies.
	 * Parameters: String customerName, String mediaTitle
	 */
	@Override
	public boolean returnMedia(String customerName, String mediaTitle) {
		Customer cust = findCustomer(customerName);
		Media med = findMedia(mediaTitle);
		
		if (cust == null || med == null) {
			return false;
		}
		
		if (cust.removeFromRent(mediaTitle)) {
			med.addCopies(1);
			return true;
		}
		
		return false;
	}
	
	/*
	 * Returns of ArrayList of the titles of media that match the search
	 * filters. If the parameters are null, the media does not have to 
	 * match that parameter.
	 * Parameters: String title, String rating, String artist, String songs
	 */
	@Override
	public ArrayList<String> searchMedia(String title, String rating, String artist, String songs) {
		ArrayList<String> arr = new ArrayList<>();
		
		for (Media s: media) {
			
			boolean matches = true;
			
			if (title != null && !(s.getTitle().equals(title))) {
				matches = false;
			}
			
			if (rating != null) {
				if (!(s instanceof Movie) || !((Movie)s).getRating().equals(rating)) {
					matches = false;
				}
			}
			
			if (artist != null) {
				if (!(s instanceof MusicAlbum) || !((MusicAlbum)s).getArtist().equals(artist)) {
					matches = false;
				}
			}
			
			if (songs != null) {
				if (!(s instanceof MusicAlbum) || !((MusicAlbum)s).getSongList().contains(songs)) {
					matches = false;
				}
			}
			
			if (matches == true) {
				arr.add(s.getTitle());
			}
		}
		
		Collections.sort(arr);
		
		return arr;
	}
	
	/*
	 * Helper method that finds a customer from the customers ArrayList
	 * based off of the customer name.
	 * Parameters: String customerName
	 */
	private Customer findCustomer(String customerName) {
		for (Customer s: customers) {
			if (s.getName().equals(customerName)) {
				return s;
			}
		}
		return null;
	}
	
	/*
	 * Helper method that finds a media from the media ArrayList
	 * based off of the media title 
	 * Parameters: String mediaTitle
	 */
	private Media findMedia(String mediaTitle) {
		for (Media s: media) {
			if (s.getTitle().equals(mediaTitle)) {
				return s;
			}
		}
		return null;
	}
}
