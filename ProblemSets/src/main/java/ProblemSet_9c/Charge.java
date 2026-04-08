package ProblemSet_9c;

public class Charge {
	private Service service;
	private double charge;
	public Charge(Service service, double charge) {
	    super();
	    this.service = service;
	    validatecharge(charge);
	    this.charge = charge;
	}
	public Service getService() {
		return service;
	}
	public double getCharge() {
		return charge;
	}
	//calculate vat finds the the vat rate
	//and makes it into a double for later calculations
	public double calculateVAT() {
		//Retrieving the type of vat
		VATRate vat = this.service.getRate();
		//finding out what vat it is
		int rate = 0;
		if (vat == VATRate.LOW) {
			//when known what vat it is setting
			//it to a double variable
			rate = 5;
		} else if (vat == VATRate.STANDARD) {
			rate = 20;
		}
		return rate;
	}
	private void validatecharge(double charge)
			throws IllegalArgumentException {
		if (charge >= 1) {
			this.charge = charge;
		} else if (charge <= 0) {
			throw new IllegalArgumentException();
		}
	}
}
