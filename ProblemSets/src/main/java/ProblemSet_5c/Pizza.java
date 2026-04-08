package ProblemSet_5c;

public class Pizza {
	private String[] toppings;
	
	public Pizza (){ 
	    super();
	    this.toppings = new String[11] ;
	  }

	public double calculateCost() {
		int length = this.toppings.length;
		int counter = 0;
		double costs = 0;
		for (int i = 0; i < length; i++) {
			if (this.toppings[i] != null) {
				counter = counter + 1;
			}
		}
		if (counter == 1) {
			costs = 9.99;
		}
		if ((counter == 2) || (counter == 3)) {
			costs = 10.99;
		}
		if ((counter == 4)||(counter == 5)) {
			costs = 11.99;
		}
		if (counter == 6) {
			costs = 12.99;
		}
		if (counter == 7) {
			costs = 13.99;
		}
		if (counter == 8) {
			costs = 14.99;
		}
		if (counter == 9) {
			costs = 15.99;
		}
		if (counter == 10) {
			costs = 14.99;
		}
		return costs;
	}

	public void addToppings(String[] toppings2) {
		this.toppings = new String[10] ;
		int length = toppings2.length;
		for (int i = 0; i < length; i++) {
			this.toppings[i] = toppings2[i];
		}
		
	}

	public Object printToppings() {
		String top = "";
		int length = this.toppings.length;
		for (int i = 0; i < length; i++) {
			if (this.toppings[i] != null) {
				top = top + this.toppings[i] + ",";
			}
			
		}
		top = top.substring(0, top.length()-1);
		return top;
	}
	
}
