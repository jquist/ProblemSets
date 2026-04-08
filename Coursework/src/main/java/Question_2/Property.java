package Question_2;

import java.util.Map;
import java.util.regex.Pattern;
import java.util.HashMap;

public abstract class Property {
	private int houseNumber;
	private String street;
	private String city;
	private String postCode;
	private int numberOfRooms;
	protected Map<Room, ITenant> rooms;
	protected double councilTax;
	protected String type;
	public Property(int houseNumber, String street,
			String city, String postCode,
			int numberOfRooms)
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
	@Override
	public String toString() {
		return houseNumber + " "
				+ street + ", " + city
				+ " " + postCode
				+ " (" + numberOfRooms
				+ " bedroom ";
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
	public void setCouncilTax(double tax) {
		this.councilTax = tax;
		int scount = 0;
		int pcount = 0;
		for (ITenant t: rooms.values()) {
			if (t.getType() == TenantType.STUDENT) {
				scount++;
			} else if (t.getType() == TenantType.PROFESSIONAL) {
				pcount++;
			}
		}
		if (scount > 0 && pcount == 0) {
			this.councilTax = 0;
		} else if (scount > 0 && pcount == 1) {
			this.councilTax = this.councilTax * 0.75;
		}
	}
	public String getType() {
		return type;
	}
	public int getNumberOfRooms() {
		return numberOfRooms;
	}
	public double getCouncilTax() {
		return councilTax;
	}
	public abstract double getPrice();
	public abstract boolean isAvailable();
	public abstract void occupy(Room r, ITenant t);
	public abstract String displayOccupiedProperty();
}
