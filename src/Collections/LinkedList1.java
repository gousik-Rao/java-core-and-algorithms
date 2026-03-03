package pack.FullStack.Advanced.Collections;

import java.util.ArrayList;
import java.util.LinkedList;

@SuppressWarnings({"rawtypes", "unchecked"})
public class LinkedList1 {
	@Override
	public String toString() {
		return "Nothing to display";
	}
	public static void main(String[] args) {
		ArrayList list = new ArrayList();
		System.out.println(list.add(30));
//		LinkedList link = new LinkedList();
//		long t = System.currentTimeMillis();
//		for(int i = 0; i < 15000000L; i++) {
//			link.add(i);
//		}
//		System.out.println(System.currentTimeMillis() - t);
//		
//		t = System.currentTimeMillis();
//		for(int i = 0; i < 15000000L; i++) {
//			list.add(i);
//		}
//		System.out.println(System.currentTimeMillis() - t);
		
		
//		Homogeneous
		LinkedList<Integer> link = new LinkedList<>();
		link.add(3001);
		link.add(3002);
		
//		Heterogeneous
		LinkedList linkH = new LinkedList();
		linkH.add("Hello");
		linkH.add(0, 3003);
		linkH.add(link.get(0));
		
		linkH.addFirst("String");
		System.out.println(list.lastIndexOf(30));

		System.out.println("Homogeneous: " + link);
		System.out.println("Heterogeneous: " + linkH);
		System.out.println("First Element: " + linkH.getFirst());
		System.out.println("Last Element: " + linkH.getLast());

		linkH.removeFirst();
		System.out.println(linkH);
		linkH.removeLast();
		System.out.println(linkH);
	}
}

