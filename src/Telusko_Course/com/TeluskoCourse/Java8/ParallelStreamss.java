package com.TeluskoCourse.Java8;

import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.List;

public class ParallelStreamss {
	public static void main(String[] args) {
		int size = 10_000;
		List<Integer> nums = new ArrayList<>(size);
		
		SecureRandom ran = new SecureRandom();
		
		for(int idx = 1; idx <= size; idx++) {
			nums.add(ran.nextInt(100));
		}
		
//		System.out.println(nums);
		
//		Sequential stream
		long startSeq = System.currentTimeMillis();
		
		int sum2 = nums.stream()
				.map(i -> {
					try { Thread.sleep(1);
					}catch(InterruptedException ie) {}
					return i * 2;
				})
				.mapToInt(i -> i)
				.sum();

		long endSeq = System.currentTimeMillis();
		
//		Parallel stream - It works with multiple threads
		long startParallel = System.currentTimeMillis();
		
		int sum3 = nums.parallelStream()
				.map(i -> {
					try { Thread.sleep(1);
					}catch(InterruptedException ie) {}
					return i * 2;
				})
				.mapToInt(i -> i)
				.sum();
		
		long endParallel = System.currentTimeMillis();
		
		System.out.println(sum2 + " ---- " + sum3);
		
		System.out.println("Sequential timing: " + (endSeq - startSeq));
		System.out.println("Parallel Stream timing: " + (endParallel - startParallel));
	}
}
