package ProblemSet_4a;


public class test {

	public static void main(String[] args) {		
		Day d = new Day("Monday");
		d.setSession(0, "COM1027", 9, 10);
		d.setSession(1, "COM1025", 15, 17);
		d.display();
		//System.out.println("COM1027: 9 - 10\n" + "COM1025: 15 - 17\n");
		//System.out.println(d.toString());
		
		Day d2 = new Day("Tuesday");
		d2.setSession(0, "COM1026", 13, 15);
		d2.display();
		//System.out.println("COM1026: 13 - 15\n");
		//System.out.println(d2.toString());
	    }
	}


