package ProblemSet_1a;

public class HelloWorld {
	//states what values can be used in the whole class
	private String message = "";
	//the constructor
	public HelloWorld(String msg) {
		//gives an initial values
		message = msg;
	}
	public String display() {
		//prints out the message
		return message;
	}
}
