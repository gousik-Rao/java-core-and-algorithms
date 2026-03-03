package pack.FullStack.Advanced.Collections;

import java.util.Collections;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;

public class Sets {
	@SuppressWarnings({ "rawtypes", "unchecked" })
	public static void main(String[] args) {
//		Sets will not allow index based methods.
//		Its data structure is hash table where no duplicates is allowed.
		Set<Integer> hash = new HashSet<>();
		hash.add(30);
		hash.add(90);
		hash.add(49);
		hash.add(75);
		hash.add(null);
		hash.remove(9);
		hash.add(49); // OOPS! no duplicate values !!
		System.out.print("HashSet: ");
		System.out.println(hash); // Doesn't maintains order.
		
		Set lhs = new LinkedHashSet<>();
		lhs.add(39);
		lhs.add("Hello");
		lhs.add('g');
		lhs.add(3 + 9);
		lhs.add(null);
		lhs.add(39); // No duplicates bro !!.
		lhs.add(null);
		System.out.print("LinkedHashSet: ");
		System.out.println(lhs); // Maintains order.
		
		Set tree = new TreeSet<>(); // We can declare it as heterogeneous, but when the first object is added, then all other objects
//									need to be same as the first object type Or else we encounter ClassCastException. As tree set compares each value for storing
		tree.add(98);
		tree.add(22);
		tree.add(40);
		tree.add((int)'E');
		tree.add(40);
		tree.add(87);
		tree.add(22); // OOPS! no duplicates
		System.out.print("TreeSet: ");
		System.out.println(tree); // Doesn't maintain insertion order.
		
		Set treeSet = new TreeSet(); // Tree set compares each String value with other using their ASCII value
		treeSet.add("w");
		treeSet.add("Hello");
		treeSet.add("tree Set");
		treeSet.add("No null values");
		System.out.println(treeSet);
		
//		To iterate in sets we use for-each loop, Iterator, Enumeration,
//		But we will not use for loop or ListIterator.
		Iterator it = treeSet.iterator();
		System.out.println("\nUsing Iterator: ");
		while(it.hasNext()) {
			System.out.print(it.next() + " ");
		}
		System.out.println("\nUsing for-each: ");
		for(Object ob : lhs) {
			System.out.print(ob + " ");
		}
		
		System.out.println("\n\nUsing Enumerations");
		Enumeration<String> en = Collections.enumeration(treeSet);
		while(en.hasMoreElements()) {
			System.out.print(en.nextElement() + " ");
		}
		
		
		
		
		
		
	}
}