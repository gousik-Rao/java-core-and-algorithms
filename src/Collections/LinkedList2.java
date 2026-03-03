package pack.FullStack.Advanced.Collections;
import java.util.LinkedList;
import java.util.ListIterator;

public class LinkedList2 {
	@SuppressWarnings({ "rawtypes", "unchecked" })
	public static void main(String[] args) {
		LinkedList link = new LinkedList();
		link.add("Hello");
		link.add(20);
		
		link.add(new Employee(101, 23000.0, "Rohit"));
		link.add(new Employee(102, 30000.0, "Kohli"));
		link.add(new LinkedList());
		
		System.out.println(link);
		
		System.out.println("\nUsing for loop: ");
		for(Object a : link) {
			System.out.println(a);
		}
		
		System.out.println("\nUsing Iterator: ");
		ListIterator it = link.listIterator();
		while(it.hasNext()) {
			System.out.println(it.next());
		}
//		Cursor will be in the end of the file after next() method finishes, now previous() prints from the last
		while(it.hasPrevious()) {
			System.out.println(it.previous());
		}
	}
}

class Employee {
	Integer id;
	Double salary;
	String name;
	
	Employee(Integer id, Double salary, String name) {
		this.id = id;
		this.name = name;
		this.salary = salary;
	}
	
	@Override
	public String toString() {
		return "[ID: " + id + ", Name: " + name + ", Salary: " + salary + "]";
	}
}
