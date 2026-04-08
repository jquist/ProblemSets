package Question_3;

public class House extends Property {
	public House(int houseNumber,
			String street, String city,
			String postCode, int numberOfRooms)
			throws IllegalArgumentException {
		super(houseNumber, street, city, postCode, numberOfRooms);
		this.type = "house";
	}

	@Override
	public String toString() {
		int available = getAvailableRooms();
		return super.toString()
				+ "house :"
				+ available + " available)";
	}
	@Override
	public double getPrice() {
		double totalPrice = 0;
		for (Room rooms: rooms.keySet()) {
			totalPrice = totalPrice + rooms.getPrice();
		}
		return totalPrice;
	}
	@Override
	public boolean isAvailable() {
		boolean avalible = false;
		if (getAvailableRooms() > 0) {
			avalible = true;
		}
		return avalible;
	}
	@Override
	public void occupy(Room r, ITenant t) {
		if (getAvailableRooms() > 0) {
			if (!this.rooms.containsKey(r)) {
				this.rooms.put(r, t);
			}
		}
	}
	@Override
	public String displayOccupiedProperty() {
		String list = toString() + "\n";
		double total = 0;
		for (Room r: rooms.keySet()) {
			list = list + "\tRoom: " + r.getPrice() + "\n";
			total = total + r.getPrice();
		}
		total = total * 12;
		list = list + "\tTotal: £"
		+ String.format("%.2f", total)
		+ " (Council Tax: £"
		+ this.councilTax + ")";
		return list;
	}
}
