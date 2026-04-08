package ProblemSet_2b;

public class Food {
	private String name;
	private double AmountOfSugar;
		
	public Food (String name, double AmountOfSugar) {
		super();
		this.name = name;
		this.AmountOfSugar = AmountOfSugar;
		}
	
	
	public String getName() {
		return name;
	}

	public Double getAmountOfSugar() {
		return AmountOfSugar;
	}
}
