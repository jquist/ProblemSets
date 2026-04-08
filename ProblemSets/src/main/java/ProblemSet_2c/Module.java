package ProblemSet_2c;

public class Module {
	private String NAME;
	private Assessment Assessment1;
	private Assessment Assessment2;
	private Assessment Assessment3;
	private double number;
	
	public Module (Assessment Assessment1, Assessment Assessment2,Assessment Assessment3){
	    super();
	    this.NAME = "COM1027";
	    this.number = 0;
	    this.Assessment1 = Assessment1;	
	    this.Assessment2 = Assessment2;
	    this.Assessment3 = Assessment3;
	  }	
	
	
	public Double calculateAverage() {
		double mark1 = this.Assessment1.getMark();
		double mark2 = this.Assessment2.getMark();
		double mark3 = this.Assessment3.getMark();
		this.number = (mark1*0.2) + (mark2*0.2) + (mark3*0.6);
		return this.number;
	}


	@Override
	public String toString() {
		double mark1 = this.Assessment1.getMark();
		double mark2 = this.Assessment2.getMark();
		double mark3 = this.Assessment3.getMark();
		double mark = (mark1*0.2) + (mark2*0.2) + (mark3*0.6);		
		return NAME + " ("+ mark +"%)";
	}	
	
	
}