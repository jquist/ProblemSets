package ProblemSet_8b;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class Counting {
	public Counting() {
	    super();
	}
	public String readTextFile(String textName) {
		String text = "";
		try {
			int counter = 0;
			BufferedReader file =
					new BufferedReader(
					new FileReader(textName));
			String s = "";
			while (s != null) {
			s = file.readLine();
			counter = counter + 1;
			text = text + displayLine(s, counter);
			}
			file.close();
			} catch (FileNotFoundException e) {
			} catch (IOException e) {
			}
		return text;
	}
	public String displayLine(String line, int counter) {
		String content = "";
		if (line != null) {
			content = line + " : " + counter + "\n";
		}
		return content;
	}
}
