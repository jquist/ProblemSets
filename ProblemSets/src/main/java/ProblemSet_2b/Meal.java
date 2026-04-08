package ProblemSet_2b;

public class Meal {
	private Food mainCourse;
	private Food dessert;
		
	public Meal (Food mainCourse, Food dessert) {
		super();
		this.mainCourse = mainCourse;
		this.dessert = dessert;
		}
	
	public Double calculateTotalSugarLevel() {
		Double sugar = this.mainCourse.getAmountOfSugar() + this.dessert.getAmountOfSugar();
		return sugar;
	}

	@Override
	public String toString() {
		String main = this.mainCourse.getName();
		String desert = this.dessert.getName();
		return "Meal [mainCourse = " + main + ", dessert = " + desert + "]";
	}	

	
	
}
