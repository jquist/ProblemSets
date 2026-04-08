/**
 * 
 */
package ProblemSet_3c;


/**
 * 
 */
public class test {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		AnnualSalary salary = new AnnualSalary();
		salary.setSalary(39999.0);

		Position companyPosition = new Position();
		companyPosition.setRoleName("Sales Person");

		Employee employee = new Employee(5678, "Joe", "Bloggs", salary, companyPosition);


		System.out.println("Bloggs, Joe (5678): Sales Person at £39999.0 (£5485.8 tax) and is not eligible for bonus.");
		System.out.println(employee.toString());
		System.out.println(employee.displayEmployeeName());
	    }

	}

