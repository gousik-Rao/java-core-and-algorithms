package pack.FullStack.Advanced.Collections;

import java.util.Vector;
import java.util.Stack;

public class Vectors { // Vector is similar to array list, but only difference is that array list increases the size by half,
//					   but vector increases the size by double which can lead to memory wastage
	
	public static void main(String[] args) {
		Vector<String> vector = new Vector<>(20);
		Stack<Integer> stack = new Stack<>();

		vector.add("Iron Man"); // It only adds the element to the list and not increases the size.
		vector.addElement("Hulk"); // It adds a new element to the list and increases the size by one 
		vector.add("Black Widow");
		vector.add("Hawk-Eye");
		vector.add("Thor");
		vector.add("Spiderman");
		vector.add("Captain America");
		vector.add("Dr.Strange");
		vector.add("Wanda");
		vector.add("Dr.Doom");
		System.out.println(vector.capacity()); // When we add values more than 10 then it doubles as 20, and it goes on......
		System.out.println(vector + "\n");
		
//		Stack
		stack.add(10); stack.add(30); stack.add(40); stack.add(50); stack.add(78);
		
		System.out.println(stack.capacity()); // Returns the capacity
		System.out.println(stack.size()); // Returns the number of elements in the stack
		System.out.println("Peek: " + stack.peek()); // This gets the element in the top of the object but not removes it
		System.out.println(stack);
		
		System.out.println("Pop: " + stack.pop()); // This returns the top of element and removes it from the stack
		System.out.println(stack);
		
		stack.push(34);
		System.out.println(stack);
		System.out.println("Search method to find position of 10 in  stack: " + stack.search(10)); // This method does'nt return the index, instead it returns the stack order in where the element is present.
//												  -1, if the element is not present in the stack.
		System.out.println(stack.search(34));
		
		
		System.out.println("\n\nUsing Lambda Expression: ");
		stack.forEach(st -> System.out.print(st + " "));
	}
}