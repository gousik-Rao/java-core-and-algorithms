package pack.Collections;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Vector;

public class Main {
	public static void main(String[] args) {
		List<Integer> list = new ArrayList<>();
		
		list.add((int)'a');
		
		List<Integer> link = new LinkedList<>(list);
//		link.add((int)'Z');
		
		list.addAll(link);
		link.addAll(list);
		
//		System.out.println(list);
//		System.out.println(link);
		
//		Similar to array list but, vector is synchronized and thread safe, as a result vector is basically slow
		List<Integer> vec = new Vector<>();
		vec.add(10);
		vec.add(90);
		
		
		
	}
}



