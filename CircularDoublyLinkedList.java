package a;

public class CircularDoublyLinkedList {

	private class Node {

		NameRecord data;
		Node next;
		Node prev;

		public Node(NameRecord data) {
			this.data = data;
			next = this;
			prev = this;
		}
	}

	private Node head;
	private int size;

	public CircularDoublyLinkedList() {
		head = new Node(null);
		size = 0;
	}

	public boolean isEmpty() {
		return head.next == head;
	}

	public int getSize() {
		return size;
	}

	private boolean sameRecord(NameRecord r1, NameRecord r2) {

		return r1.getName().equalsIgnoreCase(r2.getName()) && r1.getGender() == r2.getGender();
	}

	public NameRecord search(String name, char gender) {

		Node current = head.next;

		while (current != head) {

			if (current.data.getName().equalsIgnoreCase(name)
					&& current.data.getGender() == Character.toUpperCase(gender)) {

				return current.data.copy();
			}

			current = current.next;
		}

		return null;
	}

	public boolean insert(NameRecord record) {

		if (record == null)
			return false;

		if (search(record.getName(), record.getGender()) != null)
			return false;

		Node newNode = new Node(record.copy());

		Node current = head.next;

		while (current != head && current.data.getFrequency() >= record.getFrequency()) {

			current = current.next;
		}

		newNode.next = current;
		newNode.prev = current.prev;

		current.prev.next = newNode;
		current.prev = newNode;

		size++;

		return true;
	}

	public boolean insert(String name, char gender, int frequency) {

		try {
			NameRecord record = new NameRecord(name, gender, frequency);
			return insert(record);
		} catch (IllegalArgumentException e) {
			return false;
		}
	}

	public boolean insertOrMerge(NameRecord record) {

		if (record == null)
			return false;

		Node current = head.next;

		while (current != head) {

			if (sameRecord(current.data, record)) {

				long total = (long) current.data.getFrequency() + record.getFrequency();

				if (total > Integer.MAX_VALUE)
					return false;

				current.data.setFrequency((int) total);

				current.prev.next = current.next;
				current.next.prev = current.prev;

				Node position = head.next;

				while (position != head && position.data.getFrequency() >= current.data.getFrequency()) {

					position = position.next;
				}

				current.next = position;
				current.prev = position.prev;

				position.prev.next = current;
				position.prev = current;

				return true;
			}

			current = current.next;
		}

		return insert(record);
	}

	public NameRecord deleteRecord(String name, char gender) {

		Node current = head.next;

		while (current != head) {

			if (current.data.getName().equalsIgnoreCase(name)
					&& current.data.getGender() == Character.toUpperCase(gender)) {

				NameRecord deleted = current.data.copy();

				current.prev.next = current.next;
				current.next.prev = current.prev;

				current.next = current;
				current.prev = current;

				size--;

				return deleted;
			}

			current = current.next;
		}

		return null;
	}

	public boolean delete(String name, char gender) {
		return deleteRecord(name, gender) != null;
	}

	public boolean updateRecord(NameRecord oldRecord, NameRecord newRecord) {

		if (oldRecord == null || newRecord == null)
			return false;

		Node current = head.next;

		while (current != head) {

			if (sameRecord(current.data, oldRecord)) {

				NameRecord duplicate = search(newRecord.getName(), newRecord.getGender());

				if (duplicate != null && !sameRecord(duplicate, current.data))
					return false;

				Node target = current;

				target.prev.next = target.next;
				target.next.prev = target.prev;

				target.data = newRecord.copy();

				Node position = head.next;

				while (position != head && position.data.getFrequency() >= target.data.getFrequency()) {

					position = position.next;
				}

				target.next = position;
				target.prev = position.prev;

				position.prev.next = target;
				position.prev = target;

				return true;
			}

			current = current.next;
		}

		return false;
	}

	public boolean updateFrequency(String name, char gender, int newFrequency) {

		if (newFrequency < 0)
			return false;

		NameRecord oldRecord = search(name, gender);

		if (oldRecord == null)
			return false;

		NameRecord newRecord = oldRecord.copy();
		newRecord.setFrequency(newFrequency);

		return updateRecord(oldRecord.copy(), newRecord);
	}

	public NameRecord getMostFrequent(char gender) {

		gender = Character.toUpperCase(gender);

		Node current = head.next;

		while (current != head) {

			if (current.data.getGender() == gender)
				return current.data.copy();

			current = current.next;
		}

		return null;
	}

	public NameRecord getLeastFrequent(char gender) {

		gender = Character.toUpperCase(gender);

		Node current = head.prev;

		while (current != head) {

			if (current.data.getGender() == gender)
				return current.data.copy();

			current = current.prev;
		}

		return null;
	}

	public void display() {

		if (isEmpty()) {
			System.out.println("No names found.");
			return;
		}

		Node current = head.next;

		while (current != head) {

			System.out.println(current.data);

			current = current.next;
		}
	}

	public void displayGreaterThan(int x) {

		Node current = head.next;

		while (current != head) {

			if (current.data.getFrequency() > x)
				System.out.println(current.data);

			current = current.next;
		}
	}

	public void displayLessThan(int x) {

		Node current = head.next;

		while (current != head) {

			if (current.data.getFrequency() < x)
				System.out.println(current.data);

			current = current.next;
		}
	}

	public void displayEqualTo(int x) {

		Node current = head.next;

		while (current != head) {

			if (current.data.getFrequency() == x)
				System.out.println(current.data);

			current = current.next;
		}
	}

	public void displayWithinRange(int x, int y) {

		if (x > y) {
			System.out.println("Invalid range.");
			return;
		}

		Node current = head.next;

		while (current != head) {

			int frequency = current.data.getFrequency();

			if (frequency >= x && frequency <= y)
				System.out.println(current.data);

			current = current.next;
		}
	}

	public void clear() {

		Node current = head.next;

		while (current != head) {

			Node nextNode = current.next;

			current.next = current;
			current.prev = current;

			current = nextNode;
		}

		head.next = head;
		head.prev = head;

		size = 0;
	}

	public void displayReverse() {

		Node current = head.prev;

		while (current != head) {

			System.out.println(current.data);

			current = current.prev;
		}
	}

	public NameRecord get(int index) {

		if (index < 0 || index >= size)
			return null;

		Node current = head.next;

		for (int i = 0; i < index; i++) {
			current = current.next;
		}

		return current.data.copy();
	}

}