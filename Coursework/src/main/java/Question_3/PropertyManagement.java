package Question_3;

import java.util.ArrayList;
import java.util.List;

public class PropertyManagement {
	//creates the list of properties called properties
	private List<Property> properties;
	//Initialises the variables
	public PropertyManagement() {
		super();
		//creates a new array list from properties
		this.properties = new ArrayList<Property>();
		}
	//the add property class adds the parameter
	//type properties p into the list of houses
	public void addProperty(Property p) {
		//adds to the property list
		this.properties.add(p);
	}
	//it adds a tenant t to a properties p in room r
	public void addTenant(Property p, Room r, ITenant t) {
		//calls the occupy function in the class
		//house with object p to place tenant t in room r
		p.occupy(r, t);
	}
	public String displayInfographics() {
		int oneSeven = 0;
		int twoSix = 0;
		int threeSix = 0;
		int fiveZero = 0;
		int sixZero = 0;
		int scount = 0;
		int pcount = 0;
		for (Property p: this.properties) {
			for (ITenant t: p.getRooms().values()) {
				if (t.getAge() <= 25) {
					oneSeven++;
				} else if (t.getAge() <= 35) {
					twoSix++;
				} else if (t.getAge() <= 49) {
					threeSix++;
				} else if (t.getAge() <= 60) {
					fiveZero++;
				} else if (t.getAge() > 60) {
					sixZero++;
				}
				if (t.getType() == TenantType.STUDENT) {
					scount++;
				} else if (t.getType()
						== TenantType.PROFESSIONAL) {
					pcount++;
				}
			}
		}
		return "Confirmed Tenant Summary:\n"
		+ "17-25:" + oneSeven
		+ "\n26-35:" + twoSix
		+ "\n36-49:" + threeSix
		+ "\n50-60:" + fiveZero
		+ "\n60+:" + sixZero
		+ "\n*****\nProfessional:" + pcount
		+ "\nStudent:" + scount;
	}
	//displays all the properties in the list properties
	public String displayProperties() {
		//Initialises an empty variable for properties to be add to
		String properties = "";
		//loops through the list of properties
		for (int i = 0; i < this.properties.size(); i++) {
			//checks for each item in the list if it is null
			if (this.properties.get(i) != null) {
				//if it isn't null then it is
				//added to the string of
				//properties and makes a new line
				if (this.properties.get(i).getAvailableRooms()
						== 0) {
					properties = properties
					+ this.properties.get(i).
					displayOccupiedProperty()
					+ "\n";
				} else {
					properties = properties
					+ this.properties.get(i).toString()
					+ "\n";
				}
			}
		}
		return properties;
	}
	public String findProblematicProperty() {
		Property mostProblematic = null;
		int problemNum = 0;
		for (int i = 0; i < this.properties.size(); i++) {
			int temp = this.properties.get(i).calculateImpact();
			if (temp > problemNum) {
				problemNum = this.properties.
						get(i).calculateImpact();
				mostProblematic = this.properties.get(i);
			}
		}
		return mostProblematic.toString();
	}
	public int numberOfPropertyType(String type) {
		int amount = 0;
		if (this.properties.size() > 0) {
			for (int i = 0; i < this.properties.size(); i++) {
				if (this.properties.get(i).getType() == type) {
					amount++;
				}
			}
		}
		return amount;
	}
	public double percentageCouncilTaxExemption() {
		double percentage = 0;
		double amount = 0;
		if (this.properties.size() > 0) {
			for (int i = 0; i < this.properties.size(); i++) {
				if (this.properties.get(i).getCouncilTax()
						== 0) {
					amount++;
				}
			}
		}
		percentage = (amount / this.properties.size()) * 100;
		return percentage;
	}
	//when called a property stated
	//in parameters is removed from list of properties
	public void removeProperty(Property p) throws IllegalArgumentException {
		//checks if the list is empty
		if (this.properties.size() > 0) {
			//loops through the list of properties
			for (int i = 0; i < this.properties.size(); i++) {
				//checks each property to see
				//if it matches the stated parameter
				if (this.properties.get(i) == p) {
					//if it matches it is removed
					this.properties.remove(i);
				}
			}
		//if it is empty then an IllegalArgumentException is thrown
		} else {
			throw new IllegalArgumentException();
		}
	}
}
