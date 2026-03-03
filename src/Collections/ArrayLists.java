package pack.FullStack.Advanced.Collections;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;

@SuppressWarnings({ "unchecked", "rawtypes" })
public class ArrayLists {
	
	public static void main(String[] args) {
//		Homogeneous type 
		ArrayList<Integer> list = new ArrayList<>();
		
		list.add(10);
		list.add(10);
		list.add(null);
		System.out.println(list);
		
//		Heterogeneous type
		ArrayList list1 = new ArrayList();
		list1.addAll(list); // Adds all the elements in the list to list1
		list1.add("Vanakamda mapla");
		list1.add(null);
		list1.add(true);
		System.out.println(list1);
//		We can add all type of objects into the list when we create it as heterogeneous
	
		list1.add(3, 90); // Here value in index 3 moves to next index and all other indexes will change
		System.out.println(list1);
		
		System.out.println(list1.indexOf(null)); // Returns first occurrence
		System.out.println(list1.lastIndexOf(null)); // Returns the last occurrence
		System.out.println(list1.indexOf(10));
		
		System.out.println(list.contains(null)); // Checks if it is present
		list1.remove(null); /// If we give a value then that values first occurrence will be removed
		list1.remove(0); // If we pass an index then the value in that index is removed
		list1.remove(null);
		System.out.println(list1);
		
//		list1.removeAll(list); // This removes all the values in list1 which are matching with list
//		System.out.println(list1);
		
//		list1.retainAll(list); // This stores the values in the list1 which are matching with list
//		Opposite to removeAll()
		System.out.println(list1);
		
		list.clear(); // Removes all the elements in the list
		System.out.println(list);
		System.out.println(list.isEmpty());
		
		
//		Iterating using for loop
		System.out.println("Using for loop");
		for(Object a : list1) {
			System.out.print(a + " ");
		}
		System.out.println("\n---------------------");
		
//		Iterators and list iterators
		System.out.println("Using Iterator");
		Iterator it = list1.iterator();
		while(it.hasNext()) { 
//			Inside a while loop we should not use 2 or more next() methods as one next() will move the cursor to the next line
			System.out.print(it.next() + " ");
			Object b = it.next();
			if(b.equals(true)) {
				it.remove();
				System.out.println("\n" + b + " is removed");
			}
		}
		System.out.println("\n" + list1);
		
		System.out.println("---------------------");
//		List iterator has previous() and hasPrevious() methods
		ListIterator li = list1.listIterator();
		while(li.hasNext()) {
			System.out.print(li.next() + " ");
		}
		li.add("Hello");
		System.out.println();
//		To iterate from last using previous() and hasPrevious() methods
		while(li.hasPrevious()) {
			System.out.print(li.previous() + " ");
		}
		
	}
}
















