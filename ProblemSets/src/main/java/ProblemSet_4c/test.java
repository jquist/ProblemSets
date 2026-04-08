package ProblemSet_4c;


public class test {

	public static void main(String[] args) {
		System.out.println();


		Student bob = new Student('B', "Ross");
		bob.setModules(0, "COM1025", 40);
		bob.setModules(1, "COM1026", 55);
		bob.setModules(2, "COM1027", 67);
		bob.setModules(3, "COM1031", 85);
		bob.setModules(4, "COM1028", 60);
		bob.setModules(5, "COM1029", 70);
		bob.setModules(6, "COM1032", 60);
		bob.setModules(7, "COM1033", 57);

		System.out.println("COM1025: 40.0\n" + "COM1026: 55.0\n" + "COM1027: 67.0\n" + "COM1031: 85.0\n" + "COM1028: 60.0\n"
				+ "COM1029: 70.0\n" + "COM1032: 60.0\n" + "COM1033: 57.0\n" + "Year Average: 61%");
		System.out.println(bob.displayArray());		
		
		
		
		
		
		
		//Student anthony = new Student('A', "Hobbs");

		//anthony.setModules(1, "COM1026", 68);
		//System.out.println(68);
		//System.out.println(anthony.getModules(1).getAverage());
		//System.out.println("COM1026");
		//System.out.println(anthony.getModules(1).getCode());
	}

}
