package ProblemSet_7c;

import java.util.regex.Pattern;

public class Module {
	private String name;
	public Module(String name) {
	    super();
	    checkname(name);
	}
	private void checkname(String name) {
		String expression = "COM[0-9]{4}";
		boolean matches = Pattern.matches(expression, name);
		if (matches) {
			this.name = name;
		} else {
			this.name = "Error";
		}
	}
	public String getName() {
		return this.name;
	}
}
