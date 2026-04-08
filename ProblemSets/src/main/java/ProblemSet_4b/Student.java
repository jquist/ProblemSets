package ProblemSet_4b;

public class Student {
	private String surname;
	private char inital;
	
	public Student (char initial, String surename){ 
	    super();
	    this.surname = surename ;
	    this.inital = initial;
	  }

	public String getSurname() {
		return surname;
	}

	public char getInital() {
		return inital;
	}
	public String getStudentDetails() {
		return inital +" " + surname;
		
	}
}
