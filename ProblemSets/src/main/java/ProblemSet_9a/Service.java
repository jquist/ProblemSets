package ProblemSet_9a;

import java.util.regex.Pattern;

public class Service {
	private String code;
	private String name;
	private VATRate rate;
	public Service(String code, String name, VATRate rate) {
	    super();
	    validatename(name);
	    validatecode(code);
	    this.rate = rate;
	}
	public String getCode() {
		return code;
	}
	public String getName() {
		return name;
	}
	public VATRate getRate() {
		return rate;
	}
	private void validatecode(String code)
			throws IllegalArgumentException {
		String expression2 = "[A-Z]{4}[0-9]{5}";
		boolean matches = Pattern.matches(expression2, code);
		if (!matches) {
			throw new IllegalArgumentException();
		} else {
		    this.code = code;
		}
	}
	private void validatename(String name)
			throws NullPointerException {
		if (name != null) {
		    this.name = name;
		} else {
			throw new NullPointerException();
		}
	}
}
