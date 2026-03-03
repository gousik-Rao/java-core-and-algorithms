package com.TeluskoCourse.Collection;

import java.util.ArrayList;
import java.util.List;

public class Listss {
	public static void main(String[] args) {
		
		List<Integer> cn = new ArrayList<Integer>();
		
		cn.add(5);
		cn.add(90);
		cn.add(34);
		cn.add(5);
		
//		System.out.println(cn.get(2) + "\n");
		
		for(Object c : cn) {
			int num = (Integer) c ;
			System.out.println(num * 3);
		}
	}
}
