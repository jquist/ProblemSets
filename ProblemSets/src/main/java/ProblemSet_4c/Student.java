package ProblemSet_4c;

public class Student {
	private String surname;
	private char inital;
	private Module Modules[];
	
	public Student (char initial, String surename){ 
	    super();
	    this.surname = surename ;
	    this.inital = initial;
	    this.Modules = new Module[9];
	  }

	public void setModules(int index, String code, double d) {
		Module temp = new Module(code, d);
		this.Modules[index] = temp;
	}

	public String displayArray() {
		int index = this.Modules.length; 
		index = index -1;
		String ahh = this.Modules[0].getCode() + ": " + this.Modules[0].getAverage() + "\n";
		if (index > 1) {
			for (int i = 1; i < index; i++) {
				if (this.Modules[i] != null) {
					String no = this.Modules[i].getCode() + ": " + this.Modules[i].getAverage() + "\n";
					ahh = ahh + no;
				}
		
		
			}
		}
		int number = (int) calculateYearAverage();
		ahh = ahh + "Year Average: " + number + "%";
		return ahh;
		
	}

	public double calculateYearAverage() {
		int index = this.Modules.length; 
		int sum = 0;
		int counter = 0;
		if (index > 1) {
			for (int i = 0; i < index; i++) {
				if (this.Modules[i] != null) {
					int temp = (int) this.Modules[i].getAverage();
					sum = sum + temp;
					counter = counter + 1;
				}
			}
		}
		int average = sum / counter;
		return average;
	}

	public Module getModules(int i) {
		return this.Modules[i];
	}

	public String getStudentDetails() {
		int number = (int) calculateYearAverage();
		return inital + ". "+ surname + " " + number + "%";
		
	}


	
}
