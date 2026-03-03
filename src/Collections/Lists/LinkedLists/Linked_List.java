package pack.Collections.LinkedLists;

import java.util.*;

public class Linked_List {
	public static void main(String[] args) {
//		But in LinkedList if we need to access the element in the middle, then we need to iterate                  
//		from the beginning, as all the element are linked so performance is less compared to 
//		ArrayLists for accessing the elements.
		LinkedList<Integer> linkedList = new LinkedList<>();
		for(int i = 1; i <= 100000; i++) {
			linkedList.add(i);
		}
		System.out.println(linkedList.get(10000) + 91);
		
		
		ArrayList<Integer> arrayList = new ArrayList<>();
		for(int i = 0; i <= 10; i++) {
			arrayList.add(i);
		}
		System.out.println(arrayList);
		
		
		String m="";
		String n=" ";
		String k="a";
		System.out.println(m.isEmpty());
		System.out.println(m.isBlank());
		System.out.println(n.isEmpty()); // false
		System.out.println(n.isBlank()); // true
		System.out.println(k.isBlank());
		System.out.println(k.isEmpty());
	}
}
