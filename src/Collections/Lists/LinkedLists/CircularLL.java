package pack.Collections.LinkedLists;

public class CircularLL<T> {
	
	private Node head;
	private Node tail;
	
//	Constructor
	public CircularLL() {
		this.head = null;
		this.tail = null;
	}
	
	public void insert(T val) {
		Node node = new Node(val);
		if(head == null) {
			head = node;
			tail = node;
			return;
		}
		tail.next = node;
		node.next = head;
		tail = node;
	}
	
	public Node delete(T val) {
		Node temp = head;
		if(temp == null) {
			return null;
		}
		
		if(temp.val == val) {
			head = head.next;
			tail.next = head;
			return temp;
		}
		
		do {
			if(temp.next.val == val) {
				temp.next = temp.next.next;
				return temp.next;
			}
			temp = temp.next;
			
		}while(temp != head);
		return null;
	}
	
	public void display() {
		Node temp = head;
		if(head != null) {
			do {
				System.out.print(temp.val + " -> ");
				temp = temp.next;
			}while(temp != head);
			System.out.println("HEAD\n");
		}
	}
	
	private class Node{
		T val; 
		Node next;
		
		Node(T val){
			this.val = val;
		}
	}
	
}
