package ProblemSet_8a;

import java.util.regex.Pattern;


public class Customer {
	private String name;
	private String surname;
	public Customer(String name, String surname) {
	    super();
	    if (validateInfo(name)) {
	    this.name = name;
	    }
	    if (validateInfo(surname)) {
	    this.surname = surname;
	    }
	}
	public char getName() {
		return this.name.charAt(0);
	}
	public String getSurname() {
		return this.surname;
	}
	public void setSurname(String surname) {
		this.surname = surname;
	}
	public boolean validateInfo(String name) {
		String expression = "[A-Z][a-z]*";
		String expression2 = "[A-Z]?[a-z]*";
		boolean matches = Pattern.matches(expression2, name);
		if (!matches) {
			throw new IllegalArgumentException();
		}
		boolean matches2 = Pattern.matches(expression, name);
		return matches2;
	}
	@Override
	public String toString() {
		return this.name.charAt(0) + ". " + surname;
	}
}
