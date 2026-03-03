package com.TeluskoCourse.Java8;

public class FInterface {
	
	public static void main(String[] args) {
		
//		Using Anonymous inner class
		FI one = new FI() {
			@Override
			public int add(int x, int y) {
				System.out.println("Using Anonymous Class ");
				return x + y;
			}
		}; 
		System.out.println(one.add(23, 2));
		
//		Using Lambda Expression
		FI two = (x, y) ->  x + y;
			System.out.println("\nUsing Lambda Expression ");
		System.out.println(two.add(23, 2));
	}
}

@FunctionalInterface
interface FI{
	int add(int one, int two);
}

//class One implements FI{
//	@Override
//	public void show() {
//		System.out.println("In class one");
//	}
//}