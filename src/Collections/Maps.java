package pack.FullStack.Advanced.Collections;

import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public class Maps {
// NOTE: Map is not a member of collection interface
//	@SuppressWarnings("rawtypes")
	@SuppressWarnings("rawtypes")
	public static void main(String[] args) {
		Map<String, Integer> map = new HashMap<>();
		map.put("Vanakam", 1);
		
		map.putIfAbsent("Hello", 2);
//		map.putAll(); same as addAll();
		
		Set keys = map.keySet(); // Returns the key as a set.
		System.out.println(keys); // Displayed as a set.
		
		Collection values = map.values(); // returns the values as a collection
		System.out.println(values);
		
		Set keyValue = map.entrySet(); // Returns a set, which contains both key, value
		System.out.println(keyValue); // And displayed as a set.
		
		System.out.println(map.get("Hello")); // It gets the key position if it is present or else returns null.
		System.out.println(map.containsKey("")); // Check if the key is present or not.
		System.out.println(map.containsValue(2)); // Checks if the value is present.
		
//		map.remove("Hello"); // removes the element which matches the key
		System.out.println(map);
		
		map.replace( "Hello", 10);
		map.put("Move", 3);

		System.out.println(map);
		
		System.out.println("\nUsing for-each:");
		for(Entry<String, Integer> entry : map.entrySet()) { // Entry is a sub interface of map.
			System.out.print(entry.getKey() + ": "); // Gets the key using entrySet().
			System.out.println(entry.getValue()); // Gets the value using entrySet().
		}
		
		System.out.println("\nUsing Iterator:");
		Iterator it = map.entrySet().iterator();
		
		while(it.hasNext()) {
			System.out.println(it.next());
//			When we are iterating the collection then if we perform any operation, then we may encounter ConcurrentModificationException
//			To overcome this in maps we have "ConcurrentHashMap". It extends the HashMap class.
		}
		
		System.out.println("\nUsing Concurrent Hash Map: ");
		ConcurrentHashMap<String, Integer> cMap = new ConcurrentHashMap<>();
//		NOTE: ConcurrentHashMap will not allow null values or null keys.
		cMap.put("Beach", 4);
		cMap.put("Hotel", 23);
		cMap.put("Bar", 2);
		cMap.put("Resort", 49);
		
		Iterator ite = cMap.entrySet().iterator();
		while(ite.hasNext()) {
			cMap.put("Tea Kadai", 5); // In other data structures we can't perform other operations when we are iterating it, but in ConcurrentHashMap it is possible to do operation when iterating
			System.out.println(ite.next());
		}
		System.out.println(cMap);
	}
}
