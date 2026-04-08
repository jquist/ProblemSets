package ProblemSet_7b;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

public class Student {
	private String name;
	private String urn;
	private List<Module> moduleList;
	public Student(String name, String urn) {
	    super();
	    checkName(name);
	    checkURN(urn);
	    this.moduleList = new ArrayList<Module>();
	}
	private void checkName(String name) {
		String expression = "[A-Z][a-z]*[ ][A-Z][a-z]*";
		boolean matches = Pattern.matches(expression, name);
		if (matches) {
			this.name = name;
		} else {
			throw new IllegalArgumentException();
		}
	}
	public void addModuleList(Module module) {
		boolean inlist = false;
		for (int i = 0; i < this.moduleList.size(); i++) {
			if (this.moduleList.get(i) == module) {
				inlist = true;
			}
		}
		if (!inlist) {
			this.moduleList.add(module);
		}
	}
	public String getName() {
		return this.name;
	}
	public int getUrn() {
		return  Integer.valueOf(this.urn);
	}
	public String printModules() {
		String list = "";
		list = this.moduleList.get(0).getName();
		for (int i = 1; i < this.moduleList.size(); i++) {
			if (this.moduleList.get(i) != null) {
				list = list + ", "
			+ this.moduleList.get(i).getName();
			}
		}
		return list;
	}
	public void checkURN(String urn) {
		if (urn.length() != 5) {
			this.urn = "0";
		} else {
			this.urn = urn;
		}
	}
}
