package labs.Week_02;

public class NumberInfo {
	private int limit;
	private int value;
	
	public NumberInfo(int limit){
	    super();
	    this.value = 0;
	    this.limit = limit; 
	    		
	  }
	public int getValue() {
		return value;
	}
	public void setValue(int x) {
		//value = x;
	}
	public void increment() {
		this.value++;
		this.value = (this.value) % this.limit;
	}
	
	
	
}	

