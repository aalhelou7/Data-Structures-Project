package a;

public class YearNameManager {

	private CircularCursorArray years;

	private MyStack<Operation> undoStack;
	private MyStack<Operation> redoStack;

	public YearNameManager(int yearCapacity, int historyCapacity) {

		years = new CircularCursorArray(yearCapacity);

		undoStack = new MyStack<>(historyCapacity);
		redoStack = new MyStack<>(historyCapacity);
	}

	public int getFirstYearIndex() {
		return years.getFirstYearIndex();
	}

	public int getNextYearIndex(int index) {
		return years.getNextYearIndex(index);
	}

	public int getYearAtIndex(int index) {
		return years.getYearAtIndex(index);
	}

	public CircularDoublyLinkedList getNameListAtIndex(int index) {
		return years.getNameListAtIndex(index);
	}

	public int getYearCount() {
		return years.getSize();
	}

	public boolean insertYear(int year) {
		boolean inserted = years.insertYear(year);

		if (inserted)
			redoStack.clear();

		return inserted;
	}

	public boolean deleteYear(int year) {

		boolean deleted = years.deleteYear(year);

		if (deleted) {

			undoStack.clear();
			redoStack.clear();
		}

		return deleted;
	}

	public int searchYear(int year) {

		return years.searchYear(year);
	}

	public void displayYears() {

		years.displayYears();
	}

	public boolean loadName(int year, String name, char gender, int frequency) {

		NameRecord record;

		try {
			record = new NameRecord(name, gender, frequency);
		} catch (IllegalArgumentException e) {
			return false;
		}

		if (!years.containsYear(year)) {
			if (!years.insertYear(year))
				return false;
		}

		CircularDoublyLinkedList list = years.getNameList(year);

		 return list.insertOrMerge(record);
	}

	public boolean addName(int year, String name, char gender, int frequency) {
		if (undoStack.isFull())
			return false;

		CircularDoublyLinkedList list = years.getNameList(year);

		if (list == null)
			return false;

		NameRecord record;

		try {
			record = new NameRecord(name, gender, frequency);
		} catch (IllegalArgumentException e) {
			return false;
		}

		boolean added = list.insert(record);

		if (added) {

			Operation operation = new Operation(Operation.ADD, year, null, record);

			undoStack.push(operation);

			redoStack.clear();
		}

		return added;
	}

	public boolean deleteName(int year, String name, char gender) {
		if (undoStack.isFull())
			return false;

		CircularDoublyLinkedList list = years.getNameList(year);

		if (list == null)
			return false;

		NameRecord deleted = list.deleteRecord(name, gender);

		if (deleted == null)
			return false;

		Operation operation = new Operation(Operation.DELETE, year, deleted, null);

		undoStack.push(operation);

		redoStack.clear();

		return true;
	}

	public NameRecord searchName(int year, String name, char gender) {

		CircularDoublyLinkedList list = years.getNameList(year);

		if (list == null)
			return null;

		NameRecord result = list.search(name, gender);

		if (result == null)
			return null;

		return result.copy();
	}

	public void displayNames(int year) {

		CircularDoublyLinkedList list = years.getNameList(year);

		if (list == null) {
			System.out.println("Year not found.");
			return;
		}

		list.display();
	}

	public NameRecord getMostFrequent(int year, char gender) {

		CircularDoublyLinkedList list = years.getNameList(year);

		if (list == null)
			return null;

		return list.getMostFrequent(gender);
	}

	public NameRecord getLeastFrequent(int year, char gender) {

		CircularDoublyLinkedList list = years.getNameList(year);

		if (list == null)
			return null;

		return list.getLeastFrequent(gender);
	}

	public boolean updateName(int year, String oldName, char oldGender, String newName, char newGender,
			int newFrequency) {
		if (undoStack.isFull())
			return false;

		CircularDoublyLinkedList list = years.getNameList(year);

		if (list == null || newFrequency < 0)
			return false;

		NameRecord oldRecord = list.search(oldName, oldGender);

		if (oldRecord == null)
			return false;

		oldRecord = oldRecord.copy();

		NameRecord newRecord;

		try {
			newRecord = new NameRecord(newName, newGender, newFrequency);
		} catch (IllegalArgumentException e) {
			return false;
		}

		boolean updated = list.updateRecord(oldRecord, newRecord);

		if (!updated)
			return false;

		Operation operation = new Operation(Operation.UPDATE, year, oldRecord, newRecord);

		undoStack.push(operation);

		redoStack.clear();

		return true;
	}

	public void greaterThan(int year, int x) {

		CircularDoublyLinkedList list = years.getNameList(year);

		if (list == null) {
			System.out.println("Year not found.");
			return;
		}

		list.displayGreaterThan(x);
	}

	public void lessThan(int year, int x) {

		CircularDoublyLinkedList list = years.getNameList(year);

		if (list == null) {
			System.out.println("Year not found.");
			return;
		}

		list.displayLessThan(x);
	}

	public void equalTo(int year, int x) {

		CircularDoublyLinkedList list = years.getNameList(year);

		if (list == null) {
			System.out.println("Year not found.");
			return;
		}

		list.displayEqualTo(x);
	}

	public void withinRange(int year, int x, int y) {

		CircularDoublyLinkedList list = years.getNameList(year);

		if (list == null) {
			System.out.println("Year not found.");
			return;
		}

		list.displayWithinRange(x, y);
	}

	public boolean undo() {
		if (undoStack.isEmpty()) {
			System.out.println("No operation available for Undo.");
			return false;
		}

		if (redoStack.isFull()) {
			System.out.println("Redo Stack is full.");
			return false;
		}

		Operation operation = undoStack.pop();

		CircularDoublyLinkedList list = years.getNameList(operation.getYear());

		if (list == null) {
			undoStack.push(operation);
			return false;
		}

		boolean success = false;

		if (operation.getType() == Operation.ADD) {

			NameRecord record = operation.getNewRecord();

			success = list.delete(record.getName(), record.getGender());
		}

		else if (operation.getType() == Operation.DELETE) {

			NameRecord record = operation.getOldRecord();

			success = list.insert(record);
		}

		else if (operation.getType() == Operation.UPDATE) {

			NameRecord oldRecord = operation.getOldRecord();
			NameRecord newRecord = operation.getNewRecord();

			success = list.updateRecord(newRecord, oldRecord);
		}

		if (success) {
			redoStack.push(operation);
			return true;
		}

		undoStack.push(operation);

		return false;
	}

	public boolean redo() {
		if (redoStack.isEmpty()) {
			System.out.println("No operation available for Redo.");
			return false;
		}

		if (undoStack.isFull()) {
			System.out.println("Undo Stack is full.");
			return false;
		}

		Operation operation = redoStack.pop();

		CircularDoublyLinkedList list = years.getNameList(operation.getYear());

		if (list == null) {
			redoStack.push(operation);
			return false;
		}

		boolean success = false;

		if (operation.getType() == Operation.ADD) {

			NameRecord record = operation.getNewRecord();

			success = list.insert(record);
		}

		else if (operation.getType() == Operation.DELETE) {

			NameRecord record = operation.getOldRecord();

			success = list.delete(record.getName(), record.getGender());
		}

		else if (operation.getType() == Operation.UPDATE) {

			NameRecord oldRecord = operation.getOldRecord();
			NameRecord newRecord = operation.getNewRecord();

			success = list.updateRecord(oldRecord, newRecord);
		}

		if (success) {
			undoStack.push(operation);
			return true;
		}

		redoStack.push(operation);

		return false;
	}

	public boolean canUndo() {
		return !undoStack.isEmpty();
	}

	public boolean canRedo() {
		return !redoStack.isEmpty();
	}

	public void clearHistory() {

		undoStack.clear();
		redoStack.clear();
	}
}