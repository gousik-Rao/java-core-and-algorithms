package KunalAssignment;

import java.util.Scanner;

public class ProgramFlow {
	public static void main(String[] arg) {
		Scanner s = new Scanner(System.in);
		
		// 1. Input a year and find whether it is a leap year or not.
		
//		System.out.print("Enter a year : ");
//		int year = s.nextInt();
//		if(year % 400 == 0) {
//			System.out.println(year + " is a leap year");
//		}
//		else if(year % 100 != 0 && year % 4 == 0) {
//			System.out.println(year + " is a leap year");
//		}
//		else {
//			System.out.println(year + " is not a leap year");
//		}
		
		// 2. Take two numbers and print the sum of both.
		
//		System.out.print("Enter two numbers : ");
//		int a = s.nextInt();
//		int b = s.nextInt();
//		
//		System.out.print("Sum of "+ a +" and "+ b +" is "+ (a + b));
//		
		// 3. Take a number as input and print the multiplication table for it.
		
//		System.out.print("Enter a number : ");
//		int x = s.nextInt();
//		
//		for(int i = 1; i <= 10; i++) {
//			System.out.println(i + " x " + x + " = " + (i * x));
//		}
		
		// 4. Take 2 numbers as inputs and find their HCF and LCM.
//		System.out.print("Enter two numbers : ");
//		int x = s.nextInt();
//		int y = s.nextInt();
//		
//		int a = Math.abs(x);
//		int b = Math.abs(y);
//		int greatest = 0;
//		System.out.print("HCF of "+ x +" and "+y+" is ");
//		if( y == 0) {
//			System.out.println(x);
//		}else {
//			
//			while(y != 0) {
//				int temp = y;
//				y = x % y;
//				x = temp;
//			}
//			System.out.println(x);
//		}
//		System.out.print("LCM of "+ a +" and "+ b +" is ");
//		int lcm = a * b / x;
//		System.out.print(lcm);
		
		// 5. Keep taking numbers as inputs till the user enters ‘x’, after that print sum of all.
		int sum = 0;

		while(true) {
			System.out.print("Enter a number or press 'x'/'X' to terminate : ");
			String x = s.next();
			
			if(x.equals("x") || x.equals("X")) {
				System.out.println("Program terminated");
				break;
			}
			int y = Integer.parseInt(x);
			sum += y;
		}
		System.out.println("Sum of all numbers is "+sum);
		
		s.close();
	}
	

	
	
	
}