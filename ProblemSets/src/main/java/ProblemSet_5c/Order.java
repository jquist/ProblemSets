package ProblemSet_5c;

import java.util.ArrayList;

public class Order {
	private ArrayList<Pizza> pizzas;
	private Customer customer;
	
	public Order (Customer customer){ 
	    super();
	    this.customer = customer ;
	    this.pizzas = new ArrayList<Pizza>();
	  }

	public double calculateTotal() {
		int length = this.pizzas.size();
		Pizza temp = null;
		double cost_temp = 0;
		double cost = 0;
		for (int i = 0; i < length; i++) {
			temp = this.pizzas.get(i);
			cost_temp = temp.calculateCost();
			cost = cost + cost_temp;
		}
		return cost;
	}

	public void addPizza(Pizza pizza) {
		this.pizzas.add(pizza);
		
	}

	public String printReceipt() {
		String cusomtername = customer.toString();
		int length = this.pizzas.size(); 
		double costs = calculateTotal();
		return "Customer: "+ cusomtername + "\nNumber of Pizzas: " + length + "\nTotal Cost: " + costs;
	}
	//"Customer: J. Bloggs\n" + "Number of Pizzas: 3\n" + 
	//"Total Cost: 34.97", order.printReceipt());
}

