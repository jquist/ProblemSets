package ProblemSet_4b;


public class Classroom {
	private String room;
	private int CAPACITY;
	private Student maxStudents[];
	
	public Classroom (String room){ 
	    super();
	    this.room = room ;
	    this.CAPACITY = 20;
	    this.maxStudents = new Student[21];
	  }

	public void addStudents (int index, char inital, String Surname) {
		Student temp = new Student(inital, Surname);
		this.maxStudents[index] = temp;
	}

	public Object getRoom() {
		return this.room;
	}

	public Integer getCapacity() {
		return CAPACITY;
	}

	public String getSummary() {
		int index = this.maxStudents.length; 
		index = index -1;
		String ahh = "No students added";
		if (this.maxStudents[0] != null) {
			ahh = this.maxStudents[0].getInital() + ". " + this.maxStudents[0].getSurname() + "\n";
		}
		
		
		if (index > 1) {
			for (int i = 1; i < index; i++) {
				if (this.maxStudents[i] != null) {
					String no = this.maxStudents[i].getInital() + ". " + this.maxStudents[i].getSurname() + "\n";
					ahh = ahh + no;
				}
				
		}
	}
		return ahh;
	}

	public Integer howManyStudents() {
		int index = this.maxStudents.length; 
		index = index -1;
		int number = 0;
		if (this.maxStudents[0] != null) {
			number = number + 1;
			}
		for (int i = 1; i < index; i++) {
			if (this.maxStudents[i] != null) {
				number = number + 1;
				}
	
	
			}
		return number;
	}

}

