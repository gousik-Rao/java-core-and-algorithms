package com.TeluskoCourse.Java8;

import java.util.Arrays;
import java.util.List;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Stream;

@SuppressWarnings("unused")
public class StreamsAPI {
	public static void main(String[] args) {
		
		List<Integer> numbers = Arrays.asList(2,4,3,2,9,5,7,6);
		
		Predicate<Integer> pre = n -> n % 2 == 0;
		Function<Integer, Integer> fun = n -> n * 2;
		
//		numbers.forEach(n -> System.out.println(n));		
//		numbers.forEach(t -> System.out.println(t));
		
//		Streams can't be used again it can be used only once
//		Stream<Integer> st = numbers.stream();
//		Stream<Integer> st2 = st.filter(n -> n % 2 == 0);
//		Stream<Integer> st3 = st2.map(n -> n * 2);
//		int result = st3.reduce(0, (c, e) -> c + e);
		
		Stream<Integer> sortedValues = numbers.stream()
							.filter(n -> n % 2 == 0)
							.sorted()
							.distinct();
		
		System.out.println(sortedValues);
		
		sortedValues.forEach(n -> System.out.println(n));
		
//		st3.forEach(n -> System.out.println(n));
		
	}
}
