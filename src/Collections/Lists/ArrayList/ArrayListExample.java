package pack.Collections.ArrayList;

import java.util.ArrayList;
import java.util.Scanner;

public class ArrayListExample {
	public static void main(String[] arg) {
		Scanner s = new Scanner(System.in);
		
		// Array List Syntax
		ArrayList<Integer> list = new ArrayList<Integer>();
		list.add(10);
		list.add(100);
		list.remove(Integer.valueOf(10)); // To remove the object and not the index

		ArrayList<Integer> list1 = new ArrayList<Integer>();
		
		list1.add(24);
		System.out.println(list.contains(10));
//		
		list1.set(0, 99);
		System.out.println(list);

//		list.remove(1);
//		System.out.println(list.size());
		
		list1.addAll(list);
		System.out.println(list1);

		// input
//		for(int i = 0; i < 5; i++) {
//			list.add(s.nextInt());
//		}
		
		// get item at any index
//		for(int i = 0; i < list.size(); i++) {
//			System.out.println(list.get(i));
//			// normal list[i] will not work here as we use in Arrays.
//		}
		
		
		
		s.close();
	}
}
