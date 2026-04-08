package ProblemSet_5c;


public class test {

	public static void main(String[] args) {
		System.out.println();
		Pizza pizza = new Pizza();

		String[] toppings = new String[] { "cheese", "pepperoni", "tomato" };
		pizza.addToppings(toppings);
		System.out.println(10.99);
		System.out.println(pizza.calculateCost());
		// reset
		toppings = new String[] { "mushroom" };
		pizza.addToppings(toppings);
		System.out.println(9.99);
		System.out.println(pizza.calculateCost());
	}

}
