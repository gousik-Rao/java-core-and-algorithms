package KunalAssignment;

import java.util.Scanner;

public class Functions {
	
	public static void  main(String[] arg) {
		Functions f = new Functions();
		
		f.main();
		
	}
	
//	# [Video Link](https://youtu.be/vvanI8NRlSI)

		// 1. [Define two methods to print the maximum and the minimum number respectively among three numbers entered by the user.](https://www.java67.com/2019/05/how-to-find-largest-and-smallest-of-three-numbers-in-java.html)

	// max value
	public int max(int n1, int n2, int n3) {	
		
		// Using Math class
		int sillyMax = Math.max(n1, n2);
		int greater = Math.max(n3, sillyMax);
		
		System.out.print(greater + " is the greatest number\n");
		
		// Normal method
//		if(n1 > n2) {
//			greater = n1;
//		}else {
//			greater = n2;
//		}
//		if(greater < n3) {
//			
//			System.out.print(n3 + " is the greatest number\n");
//		}else {
//			System.out.print(greater + " is the greatest number\n");
//		}
		min(n1, n2, n3);
		return greater;
	}
	// min value
	public void min(int n1, int n2, int n3) {

		// Using Math class
		int sillyMin = Math.min(n1, n2);
		int min = Math.min(n3, sillyMin);
		System.out.print(min + " is the smallest number\n");
		
		// Normal method
//		if(n1 < n2) {
//			smaller = n1;
//		}else {
//			smaller = n2;
//		}
//		if(smaller > n3) {
//			
//			System.out.print(n3 + " is the smallest number");
//		}else {
//			System.out.print(smaller + " is the smallest number");
//		}
		
	}
	
//		2. [Define a program to find out whether a given number is even or odd.](https://www.geeksforgeeks.org/java-program-to-check-if-a-given-integer-is-odd-or-even/)
	public boolean evenOdd(int num) {
		
		if(num % 2 == 0) {
			return true;
		}else {
			return false;
		}
	}
	
	
//		3. [A person is eligible to vote if his/her age is greater than or equal to 18. Define a method to find out if he/she is eligible to vote.](https://www.efaculty.in/java-programs/voting-age-program-in-java/)
	public boolean vote(int age) {
		if(age < 18) {
			return false;
		}else {
			return true;
		}
	}
	
//		4. [Write a program to print the sum of two numbers entered by user by defining your own method.](https://code4coding.com/addition-of-two-numbers-in-java-using-method/)
		public void sumOfTwo(int a, int b) {
			int sum = a + b;
			System.out.println("Sum of "+a+" and "+b+" is :"+sum);
		}
		
	
//		5. [Define a method that returns the product of two numbers entered by user.](https://code4coding.com/java-program-to-multiply-two-numbers-using-method/)
		public int prodOfTwo(int a, int b) {
			return a * b;
		}
		
//		6. [Write a program to print the circumference and area of a circle of radius entered by user by defining your own method.](https://beginnersbook.com/2014/01/java-program-to-calculate-area-and-circumference-of-circle/)
		
		
//		7. [Define a method to find out if a number is prime or not.](https://www.geeksforgeeks.org/java-program-to-check-if-a-number-is-prime-or-not/)
		public void isPrime(int x) {
			if(value(x)) {
				System.out.println(x + " is a prime number");
			}else {
				System.out.println(x + " is not a prime number");
			}
		}
		public boolean value(int x) {
			int count = 0;
			for(int i=2; i < x; i++) {
				if(x % i == 0) {
					count++;
				}
			}
			return count == 0;
		}
		
		
//		8. [Write a program that will ask the user to enter his/her marks (out of 100). Define a method that will display grades according to the marks entered as below:](https://www.techcrashcourse.com/2017/02/java-program-to-calculate-grade-of-students.html) <br/>
//		<pre> 
//		Marks        Grade 
//		91-100         AA 
//		81-90          AB 
//		71-80          BB 
//		61-70          BC 
//		51-60          CD 
//		41-50          DD 
//		<=40          Fail 
//		</pre>
		public String marks(int marks) {
			if(marks < 0) {
				System.out.println("Enter valid marks");
				return null;
			}
			
			if(marks <= 40) {
				return "Fail";
			}else if(marks > 40 && marks <= 50) {
				return "DD";
			}else if(marks > 50 && marks <= 60) {
				return "CD";
			}else if(marks > 60 && marks <= 70) {
				return "BC";
			}else if(marks > 70 && marks <= 80) {
				return "BB";
			}else if(marks > 80 && marks <= 90) {
				return "AB";
			}else if(marks > 90 && marks <= 100) {
				return "AA";
			}
			else {
				return null;
			}
		}
//
//		9. [Write a program to print the factorial of a number by defining a method named 'Factorial'.](https://www.javatpoint.com/factorial-program-in-java)
//		Factorial of any number n is represented by n! and is equal to 1 * 2 * 3 * .... * (n-1) *n. E.g.- <br/>
//		<pre>
//		4! = 1 * 2 * 3 * 4 = 24 
//		3! = 3 * 2 * 1 = 6 
//		2! = 2 * 1 = 2 
//		Also, 
//		1! = 1 
//		0! = 1
//		</pre>
		public Integer factorial(int num) {
			int fact = 1;
			if(num == 0 || num == 1) {
				return fact;
			}
			
			for(int i=2; i <= num; i++) {
				fact = fact * i;
			}
			return fact;
		}

		public void main() {
			Scanner s = new Scanner(System.in);

			
			// 1 question
//			System.out.print("Enter 3 numbers : ");
//			int num1 = s.nextInt();
//			int num2 = s.nextInt(), num3 = s.nextInt();
//			
//			max(num1, num2, num3);
			
			// 2 question
//			System.out.print("Enter a number : ");
//			int num = s.nextInt();
//			if(num == 0) {
//				System.out.println("Neither odd Nor even number");
//			}
//			else if(evenOdd(num)) {
//				System.out.println(num + " is an even number");
//			}else {
//				System.out.println(num + " is an odd number");
//			}
			
			// 3rd question
//			System.out.print("Enter your age : ");
//			int age = s.nextInt();
//			if(age <= 0) {
//				System.out.println("Invalid age");
//				
//			}else if(vote(age)) {
//				System.out.println("You are eligible to vote");
//			}else {
//				System.out.println("You are not eligible to vote");
//			}
			
			// 4th question
//			System.out.print("Enter 2 numbers : ");
//			int a = s.nextInt();
//			int b = s.nextInt();
//			sumOfTwo(a, b);
//			System.out.print("Product of "+a+" and "+b+" : "+prodOfTwo(a, b));
			
			// 5th question
//			System.out.print("Enter your marks : ");
//			int marks = s.nextInt();
//			System.out.println("Your grade : " + marks(marks));
			
			// Factorial of a number
//			System.out.print("Enter a number : ");
//			int num = s.nextInt();
//			if(num < 0) {
//				System.out.println("Factorial not defined");
//			}else {
//				System.out.println("Factorial of "+num+" is : "+factorial(num));
//			}
			
			// Palindrome number
//			System.out.print("Enter a number to check if its a palindrome : ");
//			int num = s.nextInt();
//			if(isPalindrome(num)) {
//				System.out.println(num + " is a palindrome");
//			}else {
//				System.out.println(num + " is not a palindrome");
//			}
			
			// Prime number
//			System.out.print("Enter starting and ending number : ");
//			int num1 = s.nextInt(), num2 = s.nextInt();
//			System.out.print("Prime numbers between "+num1+" and "+num2+" : ");
//			num1ToNum2(num1, num2);
			
			// Sum of n natural numbers
//			System.out.print("Enter a number : ");
//			int num = s.nextInt();
//			if(num <= 0) {
//				System.out.println("Not a natural number");
//			}else {
//				System.out.println("Sum of first "+num+" natural numbers : " + naturalNum(num));
//			}
			
			// Given number is prime or not
//			System.out.print("Enter a number: ");
//			int x = s.nextInt();
//			isPrime(x);
			
			// Fibonacci number
//			System.out.println("Enter a number: ");
//			int x = s.nextInt();
//			fibonacci(x);
			
			// Sum and product of digits of a number
//			System.out.println("Enter a number to find the sum and product of the digits of the number: ");
//			int x = s.nextInt();
//			sumProd(x);
			
			// Pythagorean triplet
			System.out.print("Enter 3 numbers: ");
			pythagorusTriplet(s.nextInt(), s.nextInt(), s.nextInt());
			
			
			// Scanner close
			s.close();
		}
		
//		10. [Write a function to find if a number is a palindrome or not. Take number as parameter.](https://www.geeksforgeeks.org/check-if-a-number-is-palindrome/)
		public boolean isPalindrome(int num) {
			int sum = 0, temp = num;
			while(num > 0) {
				int rem = num % 10;
				sum = sum * 10 + rem;
				num /= 10;
			}
			return sum == temp;
		}
		
//		11. Convert the programs in [flow of program](01-flow-of-program.md), [first java](02-first-java.md), [conditionals & loops](03-conditionals-loops.md) assignments into functions.
/*
1. Area Of Circle Java Program
2. Area Of Triangle
3. Area Of Rectangle Program 
4. Area Of Isosceles Triangle 
5. Area Of Parallelogram
6. Area Of Rhombus
7. Area Of Equilateral Triangle
8. Perimeter Of Circle
9. Perimeter Of Equilateral Triangle
10. Perimeter Of Parallelogram
11. Perimeter Of Rectangle
12. Perimeter Of Square
13. Perimeter Of Rhombus
14. Volume Of Cone Java Program
15. Volume Of Prism
16. Volume Of Cylinder
17. Volume Of Sphere
18. Volume Of Pyramid
19. Curved Surface Area Of Cylinder
20. Total Surface Area Of Cube */
		// 21. Fibonacci Series In Java Programs
		public void fibonacci(int x) {
			int a = 0, b = 1;
			System.out.print("Fibonacci series upto " + x + ": " + a + " " + b + " ");
			for(int i = 1; i < x; ) {
				int temp = i;
				i = a + i;
				a = temp;
				System.out.print(i + " ");
			}
		}
		
		
//		22. [Subtract the Product and Sum of Digits of an Integer]
		public void sumProd(int x) {
			int sum = 0, prod = 1;
			while(x != 0) {
				int rem = x % 10;
				sum += rem;
				prod *= rem;
				x /= 10;
			}
			System.out.println("Sum of digits: " + sum + "\nProduct of digits: " + prod);
		}
//
		
//		12. [Write a function to check if a given triplet is a Pythagorean triplet or not.](https://www.geeksforgeeks.org/find-pythagorean-triplet-in-an-unsorted-array/) (A Pythagorean triplet is when the sum of the square of two numbers is equal to the square of the third number).
		public void pythagorusTriplet(int a, int b, int c) {
			double max = 0, py = 0;
			if(a == b && a == c && b == c) {
				System.out.println("All three numbers are the equal and");
				max = Math.pow(a, 2) + Math.pow(b, 2);
				py = Math.pow(c, 2);
			}else if(a > b && a >c) {
				max = Math.pow(b, 2) + Math.pow(c, 2);
				py = Math.pow(a, 2);
			}else if(b > a && b > c) {
				max = Math.pow(c, 2) + Math.pow(a, 2);
				py = Math.pow(b, 2);
			}else if(c > a && c > b) {
				max = Math.pow(a, 2) + Math.pow(b, 2);
				py = Math.pow(c, 2);
			}
			
			if(max == py) {
				System.out.println("The given numbers are a Pythagorean Triplet");
			}else {
				System.out.println("The given numbers are not a Pythagorean Triplet");
			}
		}
		
//		13. [Write a function that returns all prime numbers between two given numbers.](https://www.geeksforgeeks.org/program-to-find-prime-numbers-between-given-interval/)
		// From number1 to number2
		public void num1ToNum2(int num1, int num2) {
			for(; num1 <= num2; num1++) {
				int prime = primeNum(num1);
//				System.out.print(prime);
				if(prime != 0) {
					if(prime < num2) {
						System.out.println(prime + " ");
					}
				}
			}
		}
		// Prime number method
		public int primeNum(int num) {
			// Checking the  number is prime by taking the modulus from num - 1 to 2
			for(int i = 2; i <= Math.sqrt(num); i++) {
				if(num % i == 0) {
					return 0; // Not a prime number
				}
			}
			return num; // Prime number
		}
		
		
//		14. [Write a function that returns the sum of first n natural numbers.](https://www.geeksforgeeks.org/program-find-sum-first-n-natural-numbers/)
		public int naturalNum(int num) {
			int sum = 0;
			for(int i=1; i <= num; i++) {
				sum += i;
			}
			return sum;
		}

}
