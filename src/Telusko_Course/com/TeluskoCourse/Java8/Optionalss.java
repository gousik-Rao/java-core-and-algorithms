package com.TeluskoCourse.Java8;

import java.util.Arrays;
import java.util.List;

public class Optionalss {
	public static void main(String[] args) {
		List<String> names = Arrays.asList("Raju", "Bheem", "Kalia", "Keechack");
		
		String name = names.stream()
						.filter(n -> n.toLowerCase().contains("k"))
						.findFirst()
						.orElse("Not Found"); // This is the optional which is used to avoid NullPointerException
		
		System.out.println(name);
	}
}
