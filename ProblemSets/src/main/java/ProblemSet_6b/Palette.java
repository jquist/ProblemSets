package ProblemSet_6b;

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
		String content = "";
		boolean empty = true;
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
}
