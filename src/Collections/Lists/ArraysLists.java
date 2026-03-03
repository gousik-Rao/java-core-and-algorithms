package pack.FullStack.BasicAdvance.Collections.Lists;

import java.util.ArrayList;
import java.util.LinkedList;

public class ArraysLists {
	public static void main(String[] args) {
		ArrayList<Integer> array = new ArrayList<>();
		LinkedList<Integer> linked = new LinkedList<>();

		for(int i = 1; i < 11; i++) {
			array.add(i);
			linked.add(i);
		}
		
//		System.out.println(list);
//		list.set(9, 20);
//		System.out.println(list);
//		list.remove(0);
//		System.out.println(list.contains(9));
//		
//		list.remove(8);
//		System.out.println(list);

//		checks for the size need to be same and corresponding elements also need to be same !
//		It gives true even one lists is type ArrayList & other is LinkedList, and having the same size and same elements
		System.out.println(array.equals(linked));
//		list.clear(); // Clears the entire list values
		System.out.println(array);
		System.out.println(linked);
//		linked.clear();
		System.out.println(linked);
//		Checks if the object is contained in the list
		System.out.println(array.contains(10));
		
		array.add(5, 10);
		linked.set(5, 10);
		
		System.out.println("Array list: " + array.clone() + " \nLinked list: " + linked);
		
	}
}
