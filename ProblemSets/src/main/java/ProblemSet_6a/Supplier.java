package ProblemSet_6a;

import java.util.regex.Pattern;

public class Supplier {
	private String name;
	private String phone;
	public Supplier(String name, String phone) {
		super();
	    this.name = name;
	    checkPhone(phone);
	}
	public String getName() {
		return name;
	}
	public String getPhone() {
		return phone;
	}
	private void checkPhone(String phone) {
		String expression = "01483-?[0-9]{6}";
		boolean matches1 = Pattern.matches(expression, phone);
		if ((matches1)) {
			this.phone = phone;
		} else {
			throw new IllegalArgumentException();
		}
	}
	@Override
	public String toString() {
		return this.name + "(" + this.phone + ")";
	}
}
