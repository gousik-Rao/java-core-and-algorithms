package com.TeluskoCourse.Collection;

import java.util.Iterator;
import java.util.Set;
import java.util.TreeSet;

public class Setss {
	public static void main(String[] args) {
		Set<Integer> set = new TreeSet<>();
		
		set.add(99);
		set.add(45);
		set.add(20);
		set.add(99);
		set.add(100);
		
//		No duplicate since set will check the existing data's and if anything matches then it will override 
//		that key's value with this new same one.
		System.out.println(set);
		
		Iterator<Integer> it = set.iterator();
//		Using Iterator
		while(it.hasNext()) {
			System.out.println(it.next());
		}
	}
}
