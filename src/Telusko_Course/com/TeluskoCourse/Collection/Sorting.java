package com.TeluskoCourse.Collection;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Sorting {
	public static void main(String[] args) {
		
		Comparator<Integer> cm = (one, two) -> one%10 < two%10 ? -1 : one%10 > two%10 ? 1 : 0;             
		Comparator<String> cmSt = (one, two) -> one.length() < two.length() ? -1 : one.length() > two.length() ? 1 : 0;                      
		Comparator<Sports> sportList = (one, two) -> one.netWorth > two.netWorth ? 1 : one.netWorth < two.netWorth ? -1 : 0;
		
		List<Integer> list = new ArrayList<>();
		list.add(90);
		list.add(36);
		list.add(87);
		list.add(4);
		list.add(987);
		list.add(003);
		Collections.sort(list, cm);
//		System.out.println(list);
		
		List<String> countries = new ArrayList<>();
		countries.add("India");
		countries.add("Iceland");
		countries.add("USA");
		countries.add("Canada");
		countries.add("Japan");
		countries.add("Pakistan");
		countries.add("New Zealand");
		countries.add("Russia");
		countries.add("Mexico");
		countries.add("Argentina");
		countries.add("Portugal");
		Collections.sort(countries, cmSt);
//		System.out.println(countries);
		
		List<Sports> sport = new ArrayList<>();
		sport.add(new Sports("Cricket", 100000));
		sport.add(new Sports("Running", 75000));
		sport.add(new Sports("Football", 98000));
		Collections.sort(sport, sportList);
		
		for(Sports sp : sport) {
			System.out.println(sp);
		}
	}
}

class Sports implements Comparable<Sports>{
	String name;
	int netWorth;
	
	public Sports(String name, int netWorth) {
		this.name = name;
		this.netWorth = netWorth;
	}
	
	@Override
	public int compareTo(Sports that) {
//		Sorting based on net worth
		return this.netWorth > that.netWorth ? 1 : this.netWorth < 
				that.netWorth ? -1 : 0;
	}
	
	@Override
	public String toString() {
		return "Sports [name=" + name + ", netWorth=" + netWorth + "]";
	}
}













