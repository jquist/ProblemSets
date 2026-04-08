package Question_1;

import java.util.Map;
import java.util.regex.Pattern;
import java.util.HashMap;

public class House {
	private int houseNumber;
	private String street;
	private String city;
	private String postCode;
	private int numberOfRooms;
	private Map<Room, ITenant> rooms;
	public House(int houseNumber, String street,
			String city, String postCode, int numberOfRooms)
			throws IllegalArgumentException {
		super();
		this.houseNumber = houseNumber;
		this.street = street;
		if (validateCity(city) && validatePostCode(postCode)) {
			this.city = city;
			this.postCode = postCode;
		} else {
			throw new IllegalArgumentException();
		}
		this.numberOfRooms = numberOfRooms;
		this.rooms = new HashMap<Room, ITenant>();
		}
	public int getAvailableRooms() {
		return this.numberOfRooms - this.rooms.size();
	}
	public double getPrice() {
		double totalPrice = 0;
		for (Room rooms: rooms.keySet()) {
			totalPrice = totalPrice + rooms.getPrice();
		}
		return totalPrice;
	}
	public boolean isAvailable() {
		boolean avalible = false;
		if (getAvailableRooms() > 0) {
			avalible = true;
		}
		return avalible;
	}
	public void occupy(Room r, ITenant t) {
		if (getAvailableRooms() > 0) {
			if (!this.rooms.containsKey(r)) {
				this.rooms.put(r, t);
			}
		}
	}
	@Override
	public String toString() {
		int available = getAvailableRooms();
		return houseNumber + " "
				+ street + ", " + city
				+ " " + postCode
				+ " (" + numberOfRooms
				+ " bedroom house :"
				+ available + " available)";
	}
	private boolean validateCity(String input) throws NullPointerException {
		boolean valid = false;
		if (input == null || input == "") {
			throw new NullPointerException();
		} else {
			String expression = "Guildford";
			boolean matches = Pattern.matches(expression, input);
			if (matches) {
				valid = true;
			}
		}
		return valid;
	}
	private boolean validatePostCode(String input)
			throws NullPointerException {
		boolean valid = false;
		if (input == null || input == "") {
			throw new NullPointerException();
		} else {
			String expression = "GU[0-9][ ]?[0-9][A-Z]{2}";
			boolean matches = Pattern.matches(expression, input);
			if (matches) {
				valid = true;
			}
		}
		return valid;
	}
}
