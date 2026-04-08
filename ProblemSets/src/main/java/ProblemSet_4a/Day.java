package ProblemSet_4a;


public class Day {
	private String name;
	private Session session[];
	
	public Day (String day){ 
	    super();
	    this.name = day ;
	    this.session = new Session[5];
	  }

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	
	
	
	public Session getSessions(int index) {
		return this.session[index];
	}

	public void setSession(int index, String name, int start, int end) {
		Session temp = new Session(name, start, end);
		this.session[index] = temp;
	}

	@Override
	public String toString() {
		int index = this.session.length; 
		index = index -1;;
		String ahh = this.session[0].getSessionName() + ": " + this.session[0].getStartTime() + " - " + this.session[0].getEndTime() + "\n" ;

		
		if (index > 1) {
			for (int i = 1; i < index; i++) {
				if (this.session[i] != null) {
					String no = this.session[i].getSessionName() + ": " + this.session[i].getStartTime() + " - " + this.session[i].getEndTime() + "\n" ;
					ahh = ahh + no;
				}
				
		
		}
	}
		return ahh;
	
}
	public void display() {
		System.out.println(this.name);
		int index = this.session.length; 
		index = index -1;;
		System.out.println(this.session[0].getSessionName() + ": " + this.session[0].getStartTime() + " - " + this.session[0].getEndTime()) ;

		
		if (index > 1) {
			for (int i = 1; i < index; i++) {
				if (this.session[i] != null) {
					System.out.println(this.session[i].getSessionName() + ": " + this.session[i].getStartTime() + " - " + this.session[i].getEndTime()) ;
				}
			}
		}
		System.out.println();
	}
}