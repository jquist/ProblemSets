package Question_3;

public class Flat extends Property {
	private static final double MAINTENANCE_COSTS = 500;
	private int floor;
	public Flat(int houseNumber, String street,
			String city, String postCode,
			int numberOfRooms, int floor)
			throws IllegalArgumentException {
		super(houseNumber, street, city, postCode, numberOfRooms);
		this.floor = floor;
		this.type = "flat";
	}

	@Override
	public String toString() {
		int available = getAvailableRooms();
		return super.toString()
				+ "flat on " + floor + " floor :"
				+ available + " available)";
	}
	@Override
	public double getPrice() {
		double totalPrice = 0;
		for (Room rooms: rooms.keySet()) {
			totalPrice = totalPrice + rooms.getPrice();
		}
		totalPrice = (totalPrice * getNumberOfRooms());
		return totalPrice;
	}
	@Override
	public boolean isAvailable() {
		boolean avalible = true;
		if (this.rooms.size() > 0) {
			avalible = false;
		}
		return avalible;
	}
	@Override
	public void occupy(Room r, ITenant t) {
		if (t.getType() == TenantType.PROFESSIONAL) {
			if (getAvailableRooms() > 0) {
				if (!this.rooms.containsKey(r)) {
					this.rooms.put(r, t);
				}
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
		total = ((total * getNumberOfRooms())
				* 12)  + this.MAINTENANCE_COSTS;
		list = list + "\tTotal: £"
		+ String.format("%.2f", total)
		+ " (Council Tax: £"
		+ this.councilTax + ")";
		return list;
	}
}
