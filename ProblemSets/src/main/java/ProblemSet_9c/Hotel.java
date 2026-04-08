package ProblemSet_9c;

import java.util.ArrayList;
import java.util.List;

public class Hotel {
	//it holds the name of the hotel
	private String name;
	//A list that holds the guests per hotel
	private List<IGuest> guests;
	public Hotel(String name) {
	    super();
	    this.name = name;
	    this.guests = new ArrayList<IGuest>();
	}
	public void addGuest(IGuest guest) {
		if (guest != null) {
			this.guests.add(guest);
		}
	}
	public List<IGuest> getGuests() {
		return guests;
	}
	public String getName() {
		return name;
	}
	public String printGuestList() {
		String guestlist = this.name + " Hotel\n" + "Guest List\n";
		for (IGuest x:this.guests) {
			guestlist = guestlist + x.toString() + "\n";
		}
		return guestlist;
	}
}
