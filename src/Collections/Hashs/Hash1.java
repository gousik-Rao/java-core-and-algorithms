package pack.FullStack.BasicAdvance.Collections.Hashs;

import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

public class Hash1 implements Comparable<Hash1>, Comparator<String>{
	
	int str = 20; 
	String ss = "World";
	
	@Override
	public int compareTo(Hash1 o) {
		return this.str - o.str;
	}
	@Override
	public int compare(String o1, String o2) {
		return 0;
	}
	
	public static void main(String[] pqrs) {
//		It can't have duplicate values
		HashSet<Integer> hash = new HashSet<>();
		for (int i = 0; i <= 5; i++) {
			
			hash.add(21 - i);
		}
		System.out.println(hash + "\n");
//		Iterator is used to iterate through the hash set
		Iterator<Integer> ir = hash.iterator();
		System.out.print("Using Iterator: ");
		while(ir.hasNext()) {
			System.out.print(ir.next() + " ");
		}
		System.out.println("\n");
		System.out.println("Cloned using clone() method: " + hash.clone());
		
		
//		Hash1 h1 = new Hash1();
//		System.out.println(h1.compareTo("Gousik"));
		
		
		
		
//		It contains a key and value pair, it also can't have duplicate values
		HashMap<Integer, Character> map = new HashMap<Integer, Character>();
		char ch = 'A';
		for (int i = 1; i <= 5; i++) {
			map.put(i, ch++);
		}
//		When we put another object for the key then old object will be replaced
		map.put(3, 'Z');
		
		System.out.println("\n" + map);
		System.out.println(map.get(1));
		System.out.println(map.containsKey(3));
		
		map.remove(3); // Removes the value in the specified key
		System.out.println(map);
		
		System.out.println( map.keySet()); // Gives all the keys in the map
		System.out.println(map.replace(3, null, null));
	}
}
