package ProblemSet_8c;

public class Person {
	private String forename;
	private String surname;
	private int age;
	public Person(String name, String surname, int age) {
	    super();
	    this.forename = name;
	    this.surname = surname;
	    this.age = age;
	}
	public int getAge() {
		return this.age;
	}
	public String getForename() {
		return this.forename;
	}
	public String getSurname() {
		return this.surname;
	}
	@Override
	public String toString() {
		return this.forename + " " + this.surname + " (" + age + ")";
	}
}
