package pack.Practice.Qriosity;

import java.util.Scanner;

public class Assignment1 {
	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		Assignment1 asg = new Assignment1();
//		asg.fibonacci(s);
//		asg.oddEven(s);
//		System.out.println(asg.isPrime(s));
//		asg.table(s);
		asg.factorial(s);
	}
	
	void fibonacci(Scanner s) {
		System.out.println("Enter a number: ");
		int n = s.nextInt();
		int pre = 0, nex = 1; System.out.print(pre + " " + nex + " ");
		for(int i = 1; i < n - 1; i++) {
			int temp = pre;
			pre = nex;
			nex = temp + nex;
			System.out.print(nex + " ");
		}
	}
	
	void oddEven(Scanner s) {
		System.out.println("Enter a number to print sum of odd and even numbers within it: ");
		int x = s.nextInt();
		int odd = 0, even = 0;
		for(int i = 1; i <= x; i++) {
			if(i % 2 == 0) {
				even += i;
			}else if(i % 2 != 0) {
				odd += i;
			}
		}
		System.out.println("Odd sum: " + odd + "\nEven sum: " + even);
	}
	
	String isPrime(Scanner s) {
		System.out.print("Enter a number to check it is prime or not: ");
		int num = s.nextInt();
		if(num == 1) {
			return "Neither prime ! Nor composite";
		}else if(num <= 0) {
			return "Not Valid Input";
		}
		for(int i = 2; i <= num / 2; i++) {
			if(num % i == 0) {
				return "Not a prime number";
			}
		}
		return "Prime number";
	}
	
	void table(Scanner s) {
		System.out.print("Enter a number to print its table: ");
		int table = s.nextInt();
		for(int i = 1; i <= 10; i++) {
			System.out.println(i + " x " + table + " = " + table * i);
		}
	}
	
	void factorial(Scanner s) {
		System.out.print("Enter a number to find the factorial: ");
		int num = s.nextInt();
		long fact = 1;
		if(num < 0) { System.out.println("Incorrect Input");}
		else if(num == 0) {
			System.out.println("Factorial: " + fact);
		}
		else {
			for(int i = 1; i <= num; i++) {
				fact *= i;
			}
			System.out.println("Factorial of " + num + ": " + fact);
		}
	}
}
