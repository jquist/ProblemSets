package Question_3;

public enum Severity {
	HIGH(3), MEDIUM(2), LOW(1);
	private int weight;
	public int getWeight() {
		return this.weight;
	}
	private Severity(int weight) {
		this.weight = weight;
	}
}
