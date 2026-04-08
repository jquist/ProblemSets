package ProblemSet_5b;

import java.util.regex.Pattern;

public class GasBill {
	private String accountNumber;
	private double amount;
	private Customer customer;
	
	public GasBill (String accountNumber, double amount, Customer customer){ 
	    super();
	    if (checkAccountAccuracy(accountNumber) == false) {
	    	this.accountNumber = "Invalid Account" ;
	    } else {
	    this.accountNumber = accountNumber ;
	    }
	    this.amount = amount;
	    this.customer = customer;
	  }

	public String getAccountNumber() {
		return accountNumber;
	}

	public String getCustomer() {
		
		return customer.toString();
	}

	public boolean checkAccountAccuracy(String accountNumber2) {
		final String expression = "G[0-9]{4}-[0-9]{4}-[0-9]{4}";
		boolean matches = Pattern.matches(expression, accountNumber2);
		return matches;
	}

	public String displayAccountDetails() {
		boolean check = checkAccountAccuracy(this.accountNumber);
		if (check == true) {
			return "Gas Bill\n" + " Account Number:" + this.accountNumber + "\n" + " Customer:" + getCustomer() + "\n" + " Amount due:£" + amount +"0";
		}
		return "Gas Bill\n" + " Account Number:Invalid Account\n" + " Customer:" + getCustomer() + "\n" + " Amount due:£" + amount +"0";
	}
	//"Gas Bill\n" + " Account Number:Invalid Account\n" + " Customer:A. Wonderland\n"
	//+ " Amount due:£200.00"
}
