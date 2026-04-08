package ProblemSet_3c;

public class Employee {
	private int id;
	private String forename;
	private String surname;
	private AnnualSalary salary;
	private Position companyPosition;

	public Employee (int id,String forename, String surname, AnnualSalary salary, Position companyPosition ){
	    super();
	    this.id = id;
	    this.forename = forename;
	    this.surname = surname ;
	    this.salary= salary ;
	    this.companyPosition = companyPosition;
	  }

	public int getId() {
		return id;
	}

	public String getForename() {
		return forename;
	}

	public String getSurname() {
		return surname;
	}

	public double getSalary() {
		double cash = this.salary.getSalary();
		return cash;
	}

	public String getPositionName() {
	    String position = this.companyPosition.getRoleName();
		return position;
	}
	
	public String displayEmployeeName() {
		return  forename +""+ surname;
	}
	public boolean eligibleForBonus() {
		double cash = this.salary.getSalary();
		boolean Bonus = false;
		if (cash > 40000) {
			Bonus = true;
		}
		return Bonus;
	}

	@Override
	public String toString() {
		String position = this.companyPosition.getRoleName();
		double tax = this.salary.calculateTax();
		double cash = this.salary.getSalary();
		boolean Bonus = this.eligibleForBonus();
		if (Bonus == true) {
			return  surname + ", " + forename + " (" + id + "): " + position + " at £" + cash + " (£" + tax + " tax) and is eligible for bonus.";
		}
		return  surname + ", " + forename + " (" + id + "): " + position + " at £" + cash + " (£" + tax + " tax) and is not eligible for bonus.";
	

	}
	
}
