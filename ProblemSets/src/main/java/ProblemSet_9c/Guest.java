package ProblemSet_9c;

import java.util.ArrayList;
import java.util.List;

public class Guest implements IGuest {
	//stings to provide details of the guest
	private String forename;
	private String surname;
	private String address;
	private String telephone;
	//A list that holds the charges per guest
	private List<Charge> charges;
	public Guest(String forename, String surname,
			String address, String telephone) {
	    super();
	    this.forename = forename;
	    this.surname = surname;
	    this.address = address;
	    this.telephone = telephone;
	    this.charges = new ArrayList<Charge>();
	}
	public String getForename() {
		return forename;
	}
	public String getSurname() {
		return surname;
	}
	public String getAddress() {
		return address;
	}
	public String getTelephone() {
		return telephone;
	}
	public List<Charge> getCharges() {
		return charges;
	}
	@Override
	//adds a charge to the list of a guest charges
	public void addCharge(Service s, double c) {
		//a temporary variable is created
		// in the temporary variable a new charge
		//is created with parameters
		Charge temp = new Charge(s, c);
		// the temporary variable is added to the list
		this.charges.add(temp);
	}
	@Override
	public double calculateTotalChargeWithoutVAT() {
		double totalcharge = 0;
		for (int i = 0; i < this.charges.size(); i++) {
			if (this.charges.get(i) != null) {
				totalcharge = totalcharge
					+ this.charges.get(i).getCharge();
			}
		}
		return totalcharge;
	}
	@Override
	public double calculateVATChargeAtRate(VATRate r) {
		double totalcharge = 0;
		for (Charge x : this.charges) {
			if (x.getService().getRate() == r) {
				totalcharge = totalcharge
					+ (x.getCharge()
					* (x.calculateVAT() / 100));
			}
		}
		return totalcharge;
	}
	@Override
	public double calculateTotalChargeIncVat() {
		double totalcharge = 0;
		for (int i = 0; i < this.charges.size(); i++) {
			if (this.charges.get(i) != null) {
				totalcharge = totalcharge
					+ this.charges.get(i).getCharge()
					+ (this.charges.get(i).getCharge()
					* (this.charges.get(i).calculateVAT()
					/ 100));
			}
		}
		return totalcharge;
	}
	@Override
	public String toString() {
		return this.forename + " "
				+ this.surname + ", "
				+ this.address + ", "
				+ this.telephone;
	}
}
