package ProblemSet_5b;


// static org.junit.jupiter.api.Assertions.assertEquals;

public class test {

	public static void main(String[] args) {
		System.out.println();
		Customer customer = new Customer("Alice", "Wonderland");
	    GasBill bill = new GasBill("G1234-5678-1234", 100, customer);
		
		
	    bill = new GasBill("123456781234", 200, customer);
	    System.out.println(false);
	    System.out.println(bill.checkAccountAccuracy(bill.getAccountNumber()));
	    System.out.println("Gas Bill\n" + " Account Number:Invalid Account\n" + " Customer:A. Wonderland\n"
			+ " Amount due:£200.00");
	    System.out.println(bill.displayAccountDetails());
	    }
	}


