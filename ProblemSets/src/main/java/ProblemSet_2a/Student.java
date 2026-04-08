package ProblemSet_2a;

public class Student {
	private String forename;
	private String surname;
	private Integer age;
	public Student (String forename, String surname, Integer Age) {
		super();
		this.forename = forename;
		this.surname = surname;
		this.age = Age;
	}


	public Integer getAge() {
		return age;
	}
	
	public String getFullname() {
		String fullname = this.forename + " " + this.surname;
		return fullname;
	}

	public void setAge(Integer age) {
		this.age = age;
	}
	public void setForename(String forename) {
		this.forename = forename;
	}


	public void setSurname(String surname) {
		this.surname = surname;
	}
	
	
}
