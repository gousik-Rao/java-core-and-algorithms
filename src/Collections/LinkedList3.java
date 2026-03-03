package pack.FullStack.Advanced.Collections;
import java.util.LinkedList;

public class LinkedList3 {
	Integer id;
	Double salary;
	String name;
	
	
	
	public LinkedList3(Integer id, Double salary, String name) {
		super();
		this.id = id;
		this.salary = salary;
		this.name = name;
	}



	public static void main(String[] args) {
		LinkedList<LinkedList3> l3 = new LinkedList<>();
		
		l3.add(new LinkedList3(101, 30000.0, "Rahul"));
		l3.add(new LinkedList3(102, 34000.00, "Regu"));
		l3.add(new LinkedList3(103, 40000.00, "Lincoln"));

		for(LinkedList3 a : l3) {
			System.out.print("Name: " + a.name);
			System.out.print("\tID: " + a.id);
			System.out.println("\tSalary: " + a.name);
		}
	}
	
	@Override
	public String toString() {
		return "[ID: " + id + ", Name: " + name + ", Salary: " + salary + "]";
	}
}
