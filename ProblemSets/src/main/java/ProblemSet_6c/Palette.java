package ProblemSet_6c;

public class Palette {
	private P_COLOUR[] primaryColours;
	public Palette() {
	    super();
	    this.primaryColours = new P_COLOUR[3];
	}
	public Palette(P_COLOUR[] array) {
	    super();
	    checklength(array);
	}
	private void checklength(P_COLOUR[] array) {
		if (array.length > 3) {
			throw new IllegalArgumentException();
		} else {
			this.primaryColours = array;
		}
	}
	public void addColour(P_COLOUR colour) {
		for (int i = 0; i < 3; i++) {
			if (this.primaryColours[i] == colour) {
				break;
			} else if (this.primaryColours[i] == null) {
				this.primaryColours[i] = colour;
				break;
			}
		}
	}
	public String getColours() {
		boolean empty = true;
		String content = "";
		for (int i = 1; i <  this.primaryColours.length; i++) {
			if (this.primaryColours[i] != null) {
				empty = false;
			}
		}
		if (empty) {
			content = "No colours added";
		} else {
			String colours =  this.primaryColours[0].toString();
			for (int i = 1; i <  this.primaryColours.length; i++) {
				if (this.primaryColours[i] != null) {
					colours = colours + ", "
				+ this.primaryColours[i];
				}
			}
			content = colours;
		}
		return content;
	}
	public String mixColours() {
		String content = "";
		boolean red = false;
		boolean blue = false;
		boolean yellow = false;
		for (int i = 0; i <  this.primaryColours.length; i++) {
			if (this.primaryColours[i] != null) {
				if (this.primaryColours[i].toString()
						== "RED") {
					red = true;
				}
				if (this.primaryColours[i].toString()
						== "BLUE") {
					blue = true;
				}
				if (this.primaryColours[i].toString()
						== "YELLOW") {
					yellow = true;
				}
			}
		}
		if (red && blue && yellow) {
			content = "BLACK";
		} else if (red && blue) {
			content = "PURPLE";
		} else if (red && yellow) {
			content = "ORANGE";
		} else if (yellow && blue) {
			content = "GREEN";
		} else if (!red && !blue && !yellow) {
			content = "";
		} else {
			content = this.primaryColours[0].toString();
		}
		return content;
	}
	public String display() {
		String colours = getColours();
		String mix = mixColours();
		return colours + " = " + mix;
	}
}
