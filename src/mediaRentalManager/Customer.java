package mediaRentalManager;
import java.util.ArrayList;

public class Customer implements Comparable<Customer> {
	private String name;
	private String address;
	private String plan;
	private ArrayList<String> rented;
	private ArrayList<String> queue;
	
	public Customer (String name, String address, String plan) {
		this.name = name;
		this.address = address;
		this.plan = plan;
		rented = new ArrayList<>();
		queue = new ArrayList<>();
	}
	
	@Override
	public int compareTo(Customer o) {
		return this.name.compareTo(o.name);
	}
	
	public String getName() {
		return name;
	}
	
	public String getPlan() {
		return plan;
	}
	
	public ArrayList<String> getRented() {
		return new ArrayList<String>(rented);
	}
	
	public ArrayList<String> getQueue() {
		return new ArrayList<String>(queue);
	}
	
	public boolean addToQueue(Media media) {
		if (queue.contains(media.getTitle())) {
			return false;
		}
		queue.add(media.getTitle());
		return true;
	}
	
	public boolean canProcess(int planLimit) {
		if (plan.equals("LIMITED")) {
			if (rented.size() >= planLimit) {
				return false;
			}
		}
		
		return true;
	}
	
	public boolean processOne(String media, int planLimit) {
		if (plan.equals("LIMITED")) {
			if (!canProcess(planLimit)) {
				return false;
			}
		}
		removeFromQueue(media);
		addToRent(media);
		return true;
	}
	
	public boolean removeFromQueue(String mediaTitle) {
		for (int i = 0; i < queue.size(); i++) {
			if (queue.get(i).equals(mediaTitle)) {
				queue.remove(i);
				return true;
			}
		}
		return false;
	}
	
	public boolean addToRent(String media) {
		if (rented.contains(media)) {
			return false;
		}
		rented.add(media);
		return true;
	}
	
	public boolean removeFromRent(String mediaTitle) {
		for (int i = 0; i < rented.size(); i++) {
			if (rented.get(i).equals(mediaTitle)) {
				rented.remove(i);
				return true;
			}
		}
		return false;
	}
	
	public String toString() {
		String str =  "Name: " + name + ", Address: " + address + ", Plan: " + plan;
		str += "\nRented: " + rented.toString() + "\nQueue: " + queue.toString();
		return str;
	}
}
