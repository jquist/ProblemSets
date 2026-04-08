package ProblemSet_8c;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class PersonTracker {
	private List<Person> peoplelist;
	public PersonTracker() {
	    super();
	    this.peoplelist = new ArrayList<Person>();
	}
	public void addPerson(String name, String surname, int i) {
		Person people = new Person(name, surname, i);
		this.peoplelist.add(people);
	}
	public String getPeopleList() {
		String people = this.peoplelist.toString();
		return people;
	}
	public String displayList() {
		String text = "";
		if (this.peoplelist.size() > 0) {
			text = this.peoplelist.get(0).toString() + "\n";
			for (int i = 1; i < this.peoplelist.size(); i++) {
				text = text + this.peoplelist.get(i).toString()
						+ "\n";
			}
		}
		return text;
	}
	public String readTextFile(String textName) {
		String text = "";
		try {
			BufferedReader file =
					new BufferedReader(
					new FileReader(textName));
			String s = "";
			while (s != null) {
			s = file.readLine();
			breakline(s);
			if (s != null) {
				text = text + s;
			}
			}
			file.close();
			} catch (FileNotFoundException e) {
			} catch (IOException e) {
			}
		return text;
	}
	private void breakline(String line) {
		if (line != null) {
			String[] splitline = line.split(" ");
			String forname = splitline[0];
			String surname = splitline[1];
			int age = Integer.parseInt(splitline[2]);
			addPerson(forname, surname, age);
		}
	}
}
