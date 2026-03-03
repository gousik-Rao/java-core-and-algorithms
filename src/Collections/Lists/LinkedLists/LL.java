package pack.Collections.LinkedLists;

public class LL<T> {

	private Node head;
	private Node tail;
	private int size;
	
	public LL() {
		this.size = 0;
	}
	
//	Inserting first node in the linked list
	public void insertFirst(T value) {
		Node node = new Node(value);
		node.next = head;
		head = node;
		
		if(tail == null) {
			tail = head;
		}
		size += 1;
	}
	
//	Inserting element at the last
	public void insertLast(T value) {
		if(tail == null) {
			insertFirst(value);
			return;
		}
		
		Node node = new Node(value);
		tail.next = node;
		tail = node;
		
		size += 1;
	}
	
	public void insert(T value, int index) {
		if(index < 0 || index > size)
			throw new IndexOutOfBoundsException();
		if(index == 0) {
			insertFirst(value);
			return;
		}if(index == size) {
			insertLast(value);
			return;
		}
		
		Node temp = get(index - 1);
		
		Node node = new Node(value, temp.next);
		temp.next = node;
		
		size++;
	}
	
//	Printing all nodes in the list
	public void display() {
		Node temp = head;
		
		while(temp != null) {
			System.out.print(temp.value + " -> ");
			temp = temp.next;
		}
		System.out.println("END");
	}
	
//	Delete at the front of the list
	public T deleteFirst() {
		T val = head.value;
		head = head.next;
		
		if(head == null) {
			tail = null;
		}
		size--;
		
		return val;
	}
	
//	Delete at the last
	public T deleteLast() {
		if(size <= 1) {
			return deleteFirst();
		}
		
		Node secondLast = get(size - 2);
		T val = tail.value;
		tail = secondLast;
		tail.next = null;
		
		return val;
	}
	
	public T delete(int index) {
		if(index < 0 || index > size)
			throw new IndexOutOfBoundsException();
		if(index == 0) {
			return deleteFirst();
		}if(index == size - 1) {
			return deleteLast();
		}
		
		Node previous = get(index - 1);
		T val = previous.next.value;
		previous.next = previous.next.next;
		return val;
	}
	
	public Node find(T value) {
		Node node = head;
		while(node != null) {
			if(node.value == value) {
				return node;
			}
			node = node.next;
		}
		return null;
	}
	
	public Node get(int index) {
		Node node = head;
		for(int idx = 0; idx < index; idx++) {
			node = node.next;
		}
		return node;
	}
	
	private class Node{
		private T value;
		private Node next;
		
		public Node(T value) {
			this.value = value;
		}
		
		public Node(T value, Node next) {
			this.value = value;
			this.next = next;
		}
	}
}
