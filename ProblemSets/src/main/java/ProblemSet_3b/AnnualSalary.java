package ProblemSet_3b;

public class AnnualSalary {
	private double Salary;
	private double PERSONAL_ALLOWANCE;

	public AnnualSalary (){
	    super();
	    this.Salary = 0 ;
	    this.PERSONAL_ALLOWANCE = 12570.00 ;
	  }
	
	
	
	public double getSalary() {
		return Salary;
	}

	public void setSalary(double salary) {
		Salary = salary;
	}
	
	public double calculateTax() {
		double taxamount = 0;

		if (this.Salary < 12571) {
			taxamount = 0;
		}

		if (this.Salary > 12571) {
			double taxableincome = this.Salary;
			taxamount = 0;
			taxableincome =  taxableincome -  PERSONAL_ALLOWANCE;
			taxamount = taxamount + (taxableincome * 0.2);	
		}
		

		if (this.Salary > 50271) {
			double taxableincome = this.Salary;
			taxamount = 0;
			taxamount = taxamount + (37700 * 0.2);
			taxableincome =  taxableincome - 37700-  12570;
			taxamount = taxamount + (taxableincome * 0.4);	
		}
		
		if (this.Salary > 125140) {
			double taxableincome = this.Salary;
			taxamount = 0;
			taxamount = taxamount + (37700* 0.2);
			taxamount = taxamount + (74870 * 0.4);	
			taxableincome =  taxableincome - 74870 - 37700-  12570;
			taxamount = taxamount + (taxableincome * 0.45);	
		}
		//double amount = (this.Salary-PERSONAL_ALLOWANCE) * tax;
		return taxamount;
		//return tax;
	}

	
}
