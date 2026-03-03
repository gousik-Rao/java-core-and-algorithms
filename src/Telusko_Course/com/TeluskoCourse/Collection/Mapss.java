package com.TeluskoCourse.Collection;

import java.util.Hashtable;
import java.util.Map;

public class Mapss {
	public static void main(String[] args) {
		Map<Integer, String> avengers = new Hashtable<>();
//		The keys are set as they need to be unique and the values are list as they can have duplicates.
		avengers.put(2, "Bruce Banner");
		avengers.put(4, "Natasha Romanoff");
		avengers.put(6, "Clint Barton");
		avengers.put(5, "Thor Odinson");
		avengers.put(3, "Captain America");
		avengers.put(1, "Tony Stark");


		System.out.println(avengers.entrySet()); // returns a set
		System.out.println(avengers.values()); // returns a collection
		
		for(int key : avengers.keySet()) {
			System.out.println(key + " : " + avengers.get(key));
		}
	}
}
