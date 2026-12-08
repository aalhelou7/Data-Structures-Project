
package a;

public class CircularCursorArray {

	private static class YearNode {

		int year;
		int next;
		CircularDoublyLinkedList nameList;

		public YearNode(int year, int next, CircularDoublyLinkedList nameList) {
			this.year = year;
			this.next = next;
			this.nameList = nameList;
		}
	}

	private YearNode[] cursor;
	private int free;
	private int size;

	public CircularCursorArray(int capacity) {

		if (capacity < 2)
			throw new IllegalArgumentException("Capacity must be at least 2");

		cursor = new YearNode[capacity];

		cursor[0] = new YearNode(-1, 0, null);

		for (int i = 1; i < capacity; i++) {

			if (i == capacity - 1)
				cursor[i] = new YearNode(-1, -1, null);
			else
				cursor[i] = new YearNode(-1, i + 1, null);
		}

		free = 1;
		size = 0;
	}

	public boolean isEmpty() {
		return cursor[0].next == 0;
	}

	public boolean isFull() {
		return free == -1;
	}

	public int getSize() {
		return size;
	}

	private int alloc() {

		if (isFull())
			return -1;

		int p = free;

		free = cursor[p].next;

		cursor[p].next = -1;

		return p;
	}

	private void free(int p) {

		cursor[p].year = -1;
		cursor[p].nameList = null;

		cursor[p].next = free;

		free = p;
	}

	public boolean insertYear(int year) {

		if (searchYear(year) != -1)
			return false;

		if (isFull())
			return false;

		int prev = 0;
		int curr = cursor[0].next;

		while (curr != 0 && cursor[curr].year < year) {

			prev = curr;
			curr = cursor[curr].next;
		}

		int p = alloc();

		cursor[p].year = year;
		cursor[p].nameList = new CircularDoublyLinkedList();

		cursor[p].next = curr;
		cursor[prev].next = p;

		size++;

		return true;
	}

	public int searchYear(int year) {

		if (isEmpty())
			return -1;

		int curr = cursor[0].next;

		while (curr != 0) {

			if (cursor[curr].year == year)
				return curr;

			if (cursor[curr].year > year)
				return -1;

			curr = cursor[curr].next;
		}

		return -1;
	}

	public boolean containsYear(int year) {
		return searchYear(year) != -1;
	}

	public CircularDoublyLinkedList getNameList(int year) {

		int p = searchYear(year);

		if (p == -1)
			return null;

		return cursor[p].nameList;
	}

	public boolean deleteYear(int year) {

		if (isEmpty())
			return false;

		int prev = 0;
		int curr = cursor[0].next;

		while (curr != 0 && cursor[curr].year < year) {

			prev = curr;
			curr = cursor[curr].next;
		}

		if (curr == 0 || cursor[curr].year != year)
			return false;

		cursor[prev].next = cursor[curr].next;

		cursor[curr].nameList.clear();

		free(curr);

		size--;

		return true;
	}

	public void displayYears() {

		if (isEmpty()) {
			System.out.println("No years available.");
			return;
		}

		int curr = cursor[0].next;

		while (curr != 0) {

			System.out.println(cursor[curr].year);

			curr = cursor[curr].next;
		}
	}

	public int getFirstYear() {

		if (isEmpty())
			return -1;

		return cursor[cursor[0].next].year;
	}

	public int getLastYear() {

		if (isEmpty())
			return -1;

		int curr = cursor[0].next;

		while (cursor[curr].next != 0) {
			curr = cursor[curr].next;
		}

		return cursor[curr].year;
	}

	public int getFirstYearIndex() {
		return cursor[0].next;
	}

	public int getNextYearIndex(int index) {

		if (index <= 0 || index >= cursor.length)
			return 0;

		if (cursor[index].year == -1)
			return 0;

		return cursor[index].next;
	}

	public int getYearAtIndex(int index) {

		if (index <= 0 || index >= cursor.length)
			return -1;

		if (cursor[index].year == -1)
			return -1;

		return cursor[index].year;
	}

	public CircularDoublyLinkedList getNameListAtIndex(int index) {

		if (index <= 0 || index >= cursor.length)
			return null;

		if (cursor[index].year == -1)
			return null;

		return cursor[index].nameList;
	}
}
