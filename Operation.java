package a;

public class Operation {

	public static final int ADD = 1;
	public static final int DELETE = 2;
	public static final int UPDATE = 3;

	private int type;
	private int year;

	private NameRecord oldRecord;
	private NameRecord newRecord;

	public Operation(int type, int year, NameRecord oldRecord, NameRecord newRecord) {

		this.type = type;
		this.year = year;

		if (oldRecord != null)
			this.oldRecord = oldRecord.copy();

		if (newRecord != null)
			this.newRecord = newRecord.copy();
	}

	public int getType() {
		return type;
	}

	public int getYear() {
		return year;
	}

	public NameRecord getOldRecord() {

		if (oldRecord == null)
			return null;

		return oldRecord.copy();
	}

	public NameRecord getNewRecord() {

		if (newRecord == null)
			return null;

		return newRecord.copy();
	}
}