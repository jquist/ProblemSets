package Question_2;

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
		System.out.println(amount);
		System.out.println(this.properties.size());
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
