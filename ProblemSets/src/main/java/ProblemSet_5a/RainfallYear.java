package ProblemSet_5a;

public class RainfallYear {
	private int year;
	private double[] rainfallMonths;
	
	public RainfallYear (int year){ 
	    super();
	    this.year = year ;
	    this.rainfallMonths = new double[12];
	  }

	public int getYear() {
		return year;
	}

	public double getRainfallMonth(String month) {
		if (month == "JANUARY") {
			return this.rainfallMonths[0];
		}
		if (month == "FEBRUARY") {
			return this.rainfallMonths[1];
		}
		if (month == "MARCH") {
			return this.rainfallMonths[2];
		}
		if (month == "APRIL") {
			return this.rainfallMonths[3];
		}
		if (month == "MAY") {
			return this.rainfallMonths[4];
		}
		if (month == "JUNE") {
			return this.rainfallMonths[5];
		}
		if (month == "JULY") {
			return this.rainfallMonths[6];
		}
		if (month == "AUGUST") {
			return this.rainfallMonths[7];
		}
		if (month == "SEPTEMBER") {
			return this.rainfallMonths[8];
		}
		if (month == "OCTOBER") {
			return this.rainfallMonths[9];
		}
		if (month == "NOVEMBER") {
			return this.rainfallMonths[10];
		}
		if (month == "DECEMBER") {
			return this.rainfallMonths[11];
		}
		return 0;
	}

	public void enterData(double[] data) {
		int length = data.length;
		for (int i = 0; i < length; i++) {
			this.rainfallMonths[i] = data[i];
		}
		
	}

	public double calculateMeanRainfall() {
		int length = this.rainfallMonths.length;
		double average = 0;
		for (int i = 0; i < length; i++) {
			average = average + this.rainfallMonths[i];
		}
		
		average = average / 12;
		return average;
	}

	public double calculateHighestRainfall() {
		int length = this.rainfallMonths.length;
		double higest = this.rainfallMonths[0];

		for (int i = 1; i < length-1; i++) {
			if (higest < this.rainfallMonths[i]) {
				higest = this.rainfallMonths[i];
			}
		
		}
		return higest;
	}
	
	

}
