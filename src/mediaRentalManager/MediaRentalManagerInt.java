package mediaRentalManager;

import java.util.ArrayList;

/**
 * Interface that defines the functionality expected from
 * the media rental manager.  The two possible media we can have
 * are movies and music albums.  A movie has a title, a number of copies
 * that are available for rent, and a rating (e.g., "PG"). An album
 * has a title, a number of copies, an artist, and a list of songs (String
 * with title of songs separated by commas).
 */
public interface MediaRentalManagerInt {
	
	
	/**
	 * Adds the specified customer to the database. The address is a physical address (not e-mail).
	 * The plan options available are: <b>LIMITED</b> and <b>UNLIMITED</b>.  LIMITED 
	 * defines a default maximum of two media that can be rented.
	 */
	public void addCustomer(String name, String address, String plan);
	
	
	/**
	 * Adds the specified movie to the database.  The possible values for rating are
	 * "PG", "R", "NR".
	 */
	public void addMovie(String title, int copiesAvailable, String rating);
	
	
	/**
	 * Adds the specified album to the database.  The songs String includes
	 * a list of the title of songs in the album (song titles are separated by
	 * commas).
	 * @param title
	 * @param copiesAvailable
	 * @param artist
	 * @param songs
	 */	
	public void addAlbum(String title, int copiesAvailable, String artist, String songs);
	
	
	/** 
	 * This set the number of media associated with the LIMITED plan.
	 */
	public void setLimitedPlanLimit(int value);
	
	
	/**
	 * Returns information about the customers in the database.  The information is
	 * presented sorted by customer name.  See the public tests for the format
	 * to use.
	 */
	public String getAllCustomersInfo();
	
	
	/**
	 * Returns information about all the media (movies and albums) that are part
	 * of the database.  The information is presented sorted by media title.  See
	 * the public tests for the format to use.
	 */
	public String getAllMediaInfo();
	
	
	/**
	 * Adds the specified media title to the queue associated with a customer. 
	 */
	public boolean addToQueue(String customerName, String mediaTitle);
	
	
	/**
	 * Removes the specified media title from the customer's queue.
	 */
	public boolean removeFromQueue(String customerName, String mediaTitle);
	
	
	/**
	 * Processes the requests queue of each customer.  The customers will be processed
	 * in alphabetical order.  For each customer, the requests queue will be checked
	 * and media will be added to the rented queue, if the plan associated with 
	 * the customer allows it, and if there is a copy of the media available.
	 * For UNLIMITED plans the media will be added to the rented queue always,
	 * as long as there are copies associated with the media available.  For
	 * LIMITED plans, the number of entries moved from the requests queue to the rented
	 * queue will depend on the number of currently rented media, and whether
	 * copies associated with the media are available.
	 */
	public String processRequests();
	
	
	/**
	 * This is how a customer returns a rented media.  This method will remove the item
	 * from the rented queue and adjust any other values that are necessary (e.g., copiesAvailable)
	 */
	public boolean returnMedia(String customerName, String mediaTitle);
	
	
	/**
	 * Returns a SORTED ArrayList with media titles that satisfy the provided parameter values.
	 * If null is specified for a parameter, then that parameter should be ignore in the
	 * search.  Providing null for all parameters will return all media titles.
	 */
	public ArrayList<String> searchMedia(String title, String rating, String artist, String songs);
}
