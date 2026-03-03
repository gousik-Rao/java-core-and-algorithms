package pack.Collections.LinkedLists;

@SuppressWarnings("unused")
public class DoubleLL<T> {

	private Node head;
	
	public void insertFirst(T val) {
		Node node = new Node(val);
		node.next = head;
		node.prev = null;
		
		if(head != null)
			head.prev = node;
		
		head = node;
	}
	
	public void insertLast(T val) {
		Node node = new Node(val);
		Node last = head;

		if(head == null) {
			node.prev = null;
			head = node;
		}
		
		node.next = null;
		while(last.next != null) {
			last = last.next;
		}
		node.prev = last;
		last.next = node;
	}
	
	public void insert(T after, T val) {
		Node p = find(after);
		if(p == null) {
			System.out.println(after + " doesnot exists in the list");
			return;
		}
		
		Node node = new Node(val);
		node.next = p.next;
		p.next = node;
		node.prev = p;
		
		if(node.next != null) {
			node.next.prev = node;
		}
	}
	
	public void display() {
		Node temp = head;
		while(temp != null) {
			System.out.print(temp.value + " -> ");
			temp = temp.next;
		}
		System.out.println("END\n");
	}
	
	public void displayReverse() {
		Node last = head;
		while(last != null) {
			if(last.next == null)
				break;
			last = last.next;
		}
		 
		while(last != null) {
			System.out.print(last.value + " -> ");
			last = last.prev;
		}
		System.out.println("START\n");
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
	
	
	private class Node{
		private T value;
		private Node next;
		private Node prev;
		
		public Node(T val) {
			this.value = val;
		}
		
		public Node(T value, Node next, Node prev) {
			this.value = value;
			this.next = next;
			this.prev = prev;
		}
	}
}
