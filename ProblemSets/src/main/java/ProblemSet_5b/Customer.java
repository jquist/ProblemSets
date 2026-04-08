package ProblemSet_5b;

public class Customer {
	private String name;
	private String surename;
	
	public Customer (String name, String surename){ 
	    super();
	    this.name = name ;
	    this.surename = surename;
	  }

	public char getName() {
		char inital = name.charAt(0);
		return inital;
	}

	public String getSurname() {
		return surename;
	}

	@Override
	public String toString() {
		char inital = name.charAt(0);
		return inital + ". "+ surename;
	}
	
}
