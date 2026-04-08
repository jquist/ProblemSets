package ProblemSet_7c;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.HashMap;

public class StudentTracker {
	private List<Student> studentList;
	private Map<Integer, Student> moduleList;
	public StudentTracker() {
	    super();
	    this.studentList = new ArrayList<Student>();
	    this.moduleList = new HashMap<Integer, Student>();
	}
	public void addStudent(Student student, List<Module> moduleList) {
		this.studentList.add(student);
		for (int i = 0; i < moduleList.size(); i++) {
			if (moduleList.get(i) != null) {
				student.addModuleList(moduleList.get(i));
			}
		}
	}
	public String printStudents() {
		String statment = "";
		if (this.studentList.get(0) != null) {
			String name = this.studentList.get(0).getName();
			int urn = this.studentList.get(0).getUrn();
			statment = name + "(" + urn + ")\n";
		}
		for (int i = 1; i < this.studentList.size(); i++) {
			if (this.studentList.get(i) != null) {
				String name = this.studentList.get(i).getName();
				int urn = this.studentList.get(i).getUrn();
				statment = statment + name + "(" + urn + ")\n";
			}
		}
		return statment;
	}
	public String printModules(int urn) {
		initiliseMap();
		String content = null;
		if (this.moduleList.containsKey(urn)) {
			Student student = this.moduleList.get(urn);
			content = "URN " + urn + " is enrolled in:\n"
					+ student.printModules();
		}
		return content;
	}
	private void initiliseMap() {
		for (int i = 0; i < this.studentList.size(); i++) {
			if (this.studentList.get(i) != null) {
				int urn = this.studentList.get(i).getUrn();
				this.moduleList.put(urn,
						this.studentList.get(i));
			}
		}
	}
}
