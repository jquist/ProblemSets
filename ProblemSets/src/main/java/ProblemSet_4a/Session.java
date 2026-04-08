package ProblemSet_4a;

public class Session {
	private String sessionName;
	private int startTime;
	private int endTime;
	
	
	public Session (String name, int start, int end){
	    super();
	    this.sessionName = name ;
	    this.startTime = start ;
	    this.endTime = end ;
	  }


	public String getSessionName() {
		return sessionName;
	}


	public int getStartTime() {
		return startTime;
	}


	public int getEndTime() {
		return endTime;
	}


	public void setStartTime(int i) {
		this.startTime = i;
		
	}
	public void setEndTime(int i) {
		this.endTime = i;
		
	}




}
