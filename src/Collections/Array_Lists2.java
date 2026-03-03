package pack.FullStack.Advanced.Collections;

import java.util.ArrayList;
import java.util.ListIterator;

class Student {
	
	Integer rollNo, mark;
	String name;
	
//	Constructor
	Student(Integer rollNo, String name, Integer mark){
		this.rollNo = rollNo;
		this.name = name;
		this.mark = mark;
	}


	@Override
	public String toString() {
		return "\nRoll Number: " + rollNo +
				" Name: " + name + " Mark: " + mark;
	}
}

public class Array_Lists2 {

	public static void main(String[] args) {
		ArrayList<Student> st = new ArrayList<>();
		st.add(new Student(101, "Gousik", 91));
		st.add(new Student(102, "Shek", 93));
		st.add(new Student(103, "Sharky", 98));
		
		System.out.println(st.toString());
		
	
		ListIterator<Student> iter = st.listIterator();
		
		while(iter.hasNext()) {
			System.out.print(iter.next() + " ");
		}
	}
}