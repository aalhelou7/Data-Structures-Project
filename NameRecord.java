package a;

public class NameRecord {

	private String name;
	private char gender;
	private int frequency;

	public NameRecord(String name, char gender, int frequency) {

		if (name == null || name.trim().isEmpty())
			throw new IllegalArgumentException("Invalid name");

		gender = Character.toUpperCase(gender);

		if (gender != 'M' && gender != 'F')
			throw new IllegalArgumentException("Gender must be M or F");

		if (frequency < 0)
			throw new IllegalArgumentException("Frequency cannot be negative");

		this.name = name;
		this.gender = gender;
		this.frequency = frequency;
	}

	public String getName() {
		return name;
	}

	public char getGender() {
		return gender;
	}

	public int getFrequency() {
		return frequency;
	}

	public void setFrequency(int frequency) {
		if (frequency < 0)
			throw new IllegalArgumentException("Invalid frequency");

		this.frequency = frequency;
	}

	public void setName(String name) {
		if (name == null || name.trim().isEmpty())
			throw new IllegalArgumentException("Invalid name");

		this.name = name;
	}

	public void setGender(char gender) {

		gender = Character.toUpperCase(gender);

		if (gender != 'M' && gender != 'F')
			throw new IllegalArgumentException("Invalid gender");

		this.gender = gender;
	}

	public NameRecord copy() {
		return new NameRecord(name, gender, frequency);
	}

	@Override
	public String toString() {
		return name + " | " + gender + " | " + frequency;
	}
}