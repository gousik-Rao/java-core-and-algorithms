package pack.FullStack.Advanced.Collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

//@SuppressWarnings("rawtypes")
public class ComparatorComparable implements Comparator<Emp>, Comparable<Emp>{
//	Comparator methods
	@Override
	public int compare(Emp o, Emp t) {
		if(o.id > t.id) {
			return 1;
		}else if(o.id < t.id) {
			return -1;
		}else {
			return 0;
		}
	}
	@Override
	public boolean equals(Object o) { // Not necessary because equals() is already in Object class
		return false;
	}
	
//	Comparable methods
	@Override
	public int compareTo(Emp o) {
		return 0;
	}
	@SuppressWarnings("unchecked")
	public static void main(String[] args) {
		ArrayList<Emp> emp = new ArrayList<>();
		
		emp.add(new Emp(101, "Jerson", 45000.0));
		emp.add(new Emp(103, "Kersone", 56000.0));
		emp.add(new Emp(102, "Winston", 40000.0));
		
//		Collections.sort(); WWhich is not possible because the array list is of type Emp, so we can't compare the fields using sort method
//		So we use compare and compareTo methods for using this method.
		
		Collections.sort(emp, new ComparatorComparable()); // Here we pass the array list and the object which the comparison is based
		System.out.println(emp);
		Collections.sort(emp, new Comp());
		System.out.println(emp);
	}
}
@SuppressWarnings("rawtypes")
class Comp implements Comparator{
	public int compare(Object o, Object t) {
		Emp e1 = (Emp)o;
		Emp e2 = (Emp)t;
		
		if(e1.salary < e2.salary) {
			return -1;
		}else if(e1.salary > e2.salary) {
			return 1;
		}else {
			return 0;
		}
	}
}

class Emp {
	Integer id;
	String name;
	Double salary;
	public Emp(Integer id, String name, Double salary) {
		this.id = id;
		this.name = name;
		this.salary = salary;
	}
	public Emp() {}
	@Override
	public String toString() {
		return "ID: " + id + " Name: " + name + " Salary: " + salary + "\n";
	}
}
/*
Comparator:
 	
 
Comparable:
	It is a predefined interface present in the java.lang package.
	In comparable we can only compare based on one element.
	It has only one abstract method int compareTo(T o).
	It only supports single sort.
*/