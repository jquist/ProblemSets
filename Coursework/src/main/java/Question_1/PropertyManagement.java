package Question_1;

import java.util.ArrayList;
import java.util.List;

public class PropertyManagement {
	//creates the list of houses called properties
	private List<House> properties;
	//Initialises the variables
	public PropertyManagement() {
		super();
		//creates a new array list from houses
		this.properties = new ArrayList<House>();
		}
	//the add property class adds the parameter
	//type house p into the list of houses
	public void addProperty(House p) {
		//adds to the property list
		this.properties.add(p);
	}
	//it adds a tenant t to a house p in room r
	public void addTenant(House p, Room r, ITenant t) {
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
				properties = properties
					+ this.properties.get(i).toString()
					+ "\n";
			}
		}
		return properties;
	}
	//when called a property stated
	//in parameters is removed from list of properties
	public void removeProperty(House p) throws IllegalArgumentException {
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
