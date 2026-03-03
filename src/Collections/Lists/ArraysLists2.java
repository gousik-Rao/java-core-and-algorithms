package pack.FullStack.BasicAdvance.Collections.Lists;

import java.util.LinkedList;


public class ArraysLists2 {
	public static void main(String[] args) {
		Employee em1 = new Employee(101, 45000.0, "John", true);
		Employee em2 = new Employee(102, 55000.0, "Maradona", false);
		Employee em3 = new Employee(103, 35000.0, "Bellingham", true);
		Employee em4 = new Employee(104, 40000.0, "Julian", true);
		
		LinkedList<Employee> ll = new LinkedList<>();
		ll.add(em4);
		ll.add(em3);
		ll.add(em2);
		ll.add(em1);
		
//		for(int i = 0; i < ll.size(); i++) {
//			System.out.println(ll.get(i));
//		}
//		for(Employee ep : ll) {
//			System.out.println("Name: " + ep.name + "\nID: " + ep.id + "\nSalary: " + ep.salary + (ep.isAlive ? "\nIs Alive\n" : "\nIs Dead\n"));
//		}
		
//		various methods in linked list
		
		ll.addLast(new Employee(105, 60000, "Vinicius", true));
		ll.addFirst(new Employee(106, 69000, "Pele", false));
//		System.out.print(ll);
		
		ll.descendingIterator();
//		System.out.println(ll);
		
		System.out.println(ll.getFirst());
		System.out.println(ll.getLast());

		System.out.println(ll.indexOf(em2));
		System.out.println(ll.lastIndexOf(em1));
		
//		removes and displays the removed value
		System.out.println(ll.removeFirst());
		System.out.println(ll.remove()); // Removes the head (first element) and displays the removed object
		
//		Inserts elements into the linked list
		System.out.println(ll.offer(null));
		System.out.println(ll.offerFirst(null));
		System.out.println(ll.offerLast(null));
		System.out.println(ll);
		
		ll.remove();
		ll.removeLastOccurrence(null);
		
//		Retrieves the head of the list but not removes
		System.out.println(ll.peek());
		System.out.println(ll.peekLast()); // Retrieves the last element and displays it
		System.out.println(ll.peekFirst()); // Retrieves the first element and displays it
		
//		retrieves and removes the head of the list, or returns null if this list is empty
		System.out.println(ll.poll());
		System.out.println(ll.pollFirst()); // Retrieves and removes the first element of this list, or returns null if this list is empty.
		System.out.println(ll.pollLast()); // Retrieves and removes the last element of this list, or returns null if this list is empty.

		
		
	}
}


class Employee {
	int id;
	double salary;
	String name;
	boolean isAlive;
	
	Employee(int id, double salary, String name, boolean isAlive){
		this.id = id;
		this.isAlive = isAlive;
		this.salary = salary;
		this.name = name;
	}
	
	@Override
	public String toString() {
		return "Name: " + name + ", ID: " + id + ", Salary: " + salary + (isAlive ? ", Is Alive\n" : ", Is Dead\n");
	}
}

