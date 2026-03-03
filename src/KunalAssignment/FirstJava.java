package KunalAssignment;

import java.util.Scanner;

public class FirstJava {
	Scanner s = new Scanner(System.in);
	
//	1. Write a program to print whether a number is even or odd, also take input from the user.

	public void first() {
		System.out.print("Enter a number : ");
		int num1 = s.nextInt();
		if(num1 == 0) {
			System.out.println("Neither odd or even");
		}
		else if(num1 % 2 == 0) {
			System.out.println("Even number");
		}else {
			System.out.println("Odd number");
		}
	}
	
//	2. Take name as input and print a greeting message for that particular name.
	public void second() {
		System.out.print("Enter your name : ");
		String name = s.nextLine();
		System.out.println("Hello "+name+", How are you ?");
	}
	
//	3. Write a program to input principal, time, and rate (P, T, R) from the user and find Simple Interest.
	public void third() {
		System.out.print("Enter the principle amount : ");
		double principle = s.nextDouble();
		System.out.print("Enter rate of intrest : ");
		double rateInt = s.nextDouble();
		System.out.print("Enter no. years for return : ");
		int t = s.nextInt();
		
		// formula for simple intrest : (P * R * T) / 100 ,, formula for total amount after the time period :  P(1 + rt)
//		double intRate = rateInt / 100;
		double simpInt = (principle * rateInt * t) / 100;
		
		System.out.printf("Simple Intrest : %.2f", simpInt);
	}
	
//	4. Take in two numbers and an operator (+, -, *, /) and calculate the value.(Use if conditions)
	public void main() {
		System.out.print("Enter 2 numbers : ");
		int a = s.nextInt(), b =s.nextInt();
		System.out.print("Enter Operator : ");
		String str = s.next();
		char c = str.charAt(0);
		
		if(c == '+') {
			int sum = a + b;
			System.out.println("Sum = " + sum);
		}else if(c == '-'){
			int sub = a - b;
			System.out.println("Subtraction = " + sub);
		}else if(c == '*') {
			int prod = a * b;
			System.out.println("Product = " + prod);
		}
		else if(c == '/') {
			double div = a / b;
			System.out.println("Division value = " + div);
		}else if(c == '%') {
			double mod = a  % b;
			System.out.println("Modulus = " + mod);
		}else {
			System.out.println("Error");
		}
		
	}
	
//	5. Take 2 numbers as input and print the largest number.
	public void fifth() {
		System.out.println("Enter 2 numbers : ");
		int a = s.nextInt();
		int b = s.nextInt();
		if(a > b) {
			System.out.println(a+" is greater than "+b);
		}else if(a == b) {
			System.out.println("Both numbers are same");
		}else {
			System.out.println(b+" is greater than "+a);
		}
	}
	
//	6. Input currency in rupees and output in USD.
	public void sixth() {
		System.out.println("Enter amount in INR : ");
		double amount = s.nextDouble();
		double usd = amount / 83.47;
		System.out.println("Similar USD value : " + usd);
		
	}
	
//	7. To calculate Fibonacci Series up to n numbers.
	public void seventh() {
		int a = 0, b = 1;
		System.out.print("Enter value of n : ");
		int n = s.nextInt();
		System.out.print("Fibonacci numbers upto " + n +" : \n"+ a +" " + b + " ");
		while(b < n) {
			int c = a+b;
			a = b;
			b = c;
			System.out.print(c + " ");
		}
		
	}
	
//	8. To find out whether the given String is Palindrome or not.
	public void eighth() {
		 System.out.println("Enter a String to check whether it's a Palindrome or not: ");
		 String str = s.nextLine();
		 String org = str.toLowerCase();
		 String str2 = "";
//		 StringBuilder st = new StringBuilder();
		 for(int i = str.length() - 1; i >= 0; i--) {
			 char c = org.charAt(i);
			 str2 += c;
//			 st.append(c);
		 }
		 if(org.equals(str2)) {
			 System.out.println(str + " is a palindrome.");
		 }
		 else {
			 System.out.println(str + " is not a palindrome.");
		 }
	    
	}
	
//	9. To find Armstrong Numbers between two given number.
	public void ninth() {
		System.out.println("Enter two numbers to print all Armstrong numbers within that range : ");
		int num1 = s.nextInt();
		int num2 = s.nextInt();
		System.out.println("\nArmstrong numbers from "+num1+" to "+num2);
		for(int i = num1; i <= num2; i++) {
			int rem = 0, sum = 0, temp = i;
			int digits = String.valueOf(i).length();
			if(i >= 2 && i <= 9) {
				continue;
			}
			while(temp != 0) {
				rem = temp % 10;
				sum += Math.pow(rem, digits);
				temp /= 10;
			}
			if(sum == i) {
				System.out.println(sum);
			}
		}
		
	}
	
	
	
	public static void main(String[] arg) {

		FirstJava f = new FirstJava();
		
//		f.first();
//		f.second();
		f.third();
//		f.main();
//		f.fifth();
//		f.sixth();
//		f.seventh();
//		f.eighth();
//		f.ninth();
		
	}
}
