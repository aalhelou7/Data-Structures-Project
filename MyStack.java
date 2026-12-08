package a;

public class MyStack<T> {

	private class Node {
		T data;
		Node next;

		public Node(T data) {
			this.data = data;
			next = null;
		}
	}

	private Node top;
	private int size;
	private int capacity;

	public MyStack(int capacity) {

		if (capacity <= 0)
			throw new IllegalArgumentException("Invalid stack capacity");

		this.capacity = capacity;
		top = null;
		size = 0;
	}

	public boolean isEmpty() {
		return top == null;
	}

	public boolean isFull() {
		return size == capacity;
	}

	public int getSize() {
		return size;
	}

	public int getCapacity() {
		return capacity;
	}

	public boolean push(T data) {

		if (isFull())
			return false;

		Node newNode = new Node(data);

		newNode.next = top;
		top = newNode;

		size++;

		return true;
	}

	public T pop() {

		if (isEmpty())
			return null;

		T data = top.data;

		top = top.next;
		size--;

		return data;
	}

	public T peek() {

		if (isEmpty())
			return null;

		return top.data;
	}

	public void clear() {

		top = null;
		size = 0;
	}
}