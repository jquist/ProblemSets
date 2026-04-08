package Question_2;

import java.util.regex.Pattern;

public class Tenant implements ITenant {
	private String forename;
	private String surname;
	private int age;
	private TenantType type;
	public Tenant(String forename, String surname,
			int age, TenantType type)
			throws IllegalArgumentException {
		super();
		if (validateName(forename) && validateName(surname)) {
			this.forename = forename;
			this.surname = surname;
		} else {
			throw new IllegalArgumentException();
		}
		validateAge(age);
		this.type = type;
	}
	@Override
	public int getAge() {
		return this.age;
	}
	@Override
	public String getName() {
		return this.forename + " " + this.surname;
	}
	@Override
	public TenantType getType() {
		return this.type;
	}
	private void validateAge(int age)
			throws IllegalArgumentException,
			NullPointerException {
		if (age == 0) {
			throw new NullPointerException();
		} else if (age > 16) {
			this.age = age;
		} else {
			throw new IllegalArgumentException();
		}
	}
	private boolean validateName(String name) throws NullPointerException {
		boolean valid = false;
		if (name == null || name == "") {
			throw new NullPointerException();
		} else {
			String expression = "[A-Z][a-z]*";
			boolean matches = Pattern.matches(expression, name);
			if (matches) {
				valid = true;
			}
		}
		return valid;
	}
}
