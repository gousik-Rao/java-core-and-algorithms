package pack.FullStack.BasicProblems;

import java.util.Scanner;

public class Recursion {
	static Scanner s = new Scanner(System.in);

	public static void main(String[] arg) {		
		
			Recursion rn = new Recursion();
			
			// Multiples of 4 and 6
			
//			System.out.print("Multiples of 4 and six are : ");
//			rn.multiples(1);
			
			// Sum of even numbers in a input
			
//			System.out.print("Sum of even numbers in the given input : " + rn.sumOfEven(48254, 0));
			
			// Product of odd numbers in a given input
			
//			System.out.print("Product of odd numbers in the given input : " + rn.oddProduct(365, 1));
	
			
			// Sum of Input given
			
//			System.out.println("Enter a number : ");
//			int num1 = s.nextInt();
//			System.out.println("Sum of the digits of the given number : " + rn.sumOfInput(num1, 0));
			
			// Pattern Problems
			
//			rn.slantLine(5, 0, 0);
//			rn.hollowRect(5,0,0);
//			rn.trianglePat(5, 0, 0);
//			rn.alternatePat(5,1,1,'A');
			
			
			
			System.out.print("Enter a number : ");
			int num = s.nextInt();
//			int temp = num;
//			
//			// factors of a number
			
//			System.out.print("Factors of "+num+" are : ");
//			rn.factor(num, 1);
//			
//			// Factorial of a number
			
//			long fact = rn.factorial(num, 1, 1);
//			System.out.println("\nFactorial of "+num+" is "+fact);
//			
//			// Palindrome number
//			int sum = rn.isPalindrome(num, 0);
//			
//			if(num == sum) {
//				System.out.println(num + " is a palindrome number");
//			}else {
//				System.out.println(num + " is not a palindrome number");
//			}
//			
//			// Perfect number 
//			
//			int perfect = rn.perfectNum(num, 0, 1);
//			if(num == perfect) {
//				System.out.println(num+" is a perfect number");
//			}else {
//				System.out.println(num+" is not a perfect number");
//			}
			
			//  Strong number
			
//			if(rn.strongNum(num, 0, temp)) {
//				System.out.println(temp+" is a strong Number");
//			}else {
//				System.out.println(temp+" is not a strong number");
//			}
			
			// Fibonacci series
//			System.out.print("\nFibonacci series upto "+ num + " : [0, 1");
//			rn.nthFibonacci(num, 0, 1, 0);
			
			// Sum of numbers from 1 to n
			System.out.println("Sum of "+num+" numbers : " + rn.sumOf(num, 0));

			
			
//			int x = 5;
//			switch(x) {
//			case 1 -> System.out.println("One");
//			case 2 -> System.out.println("Two");
//			case 3 -> System.out.println("Three");
//			case 4 -> System.out.println("Four");
//			case 5 -> System.out.println("\nFive");
//			}
	}
	
	// print alternate values 1 A 3 $ 5 ...
	public void alternatePat(int num, int i, int j, char c) {
		if(num > i) {
			if(j < num) {
				if(j % 2 == 0 && i % 2 != 0) {
					System.out.print(c+" ");
				}else if(i % 2 == 0 && j % 2 != 0) {
					System.out.print(c+" ");
				}
				else {
					System.out.print(j+" ");
				}
				c++;
				alternatePat(num, i, ++j, c);
				
			}else {
				System.out.println();
				alternatePat(num, ++i, 1, 'A');
			}
			
		}
		
	}
	
	// Hollow Rectangle
	public void hollowRect(int num, int i, int j) {
		// Using recursion
		if(num > i) {
			if(num > j) {
				if(i == 0 || j == 0 || i == num - 1 || j == num - 1) {
					System.out.print("*");
				}else {
					System.out.print(" ");
				}
				hollowRect(num, i, ++j);
			}else {
				System.out.println();
				hollowRect(num, ++i, 0);
			}
		}
		
//		for(int i=0; i < num; i++) {
//			for(int j=0; j < num ; j++) {
//				if(i == 0 || i == num - 1) {
//					System.out.print("*");
//				}else if(j == 0 || j == num - 1){
//					System.out.print("*");
//				}
//				else {
//					System.out.print(" ");
//				}
//			}
//			System.out.println();
//		}
	}
		
	// Pattern : Slant line
	public void slantLine(int num, int i, int j) {
		// using recursion
		if(num > i) {
			if(j <= i) {
				if(i == j) {
					System.out.print("* ");
				}else {
					System.out.print("  ");
				}
				slantLine(num, i, ++j);
			}else {
				System.out.println();
				slantLine(num, ++i, 0);
			}
			
		}
		
//		for(int i=0; i < num; i++) {
//			for(int j=0; j <= i; j++) {
//				if(i == j) {
//					System.out.print("*");
//				}
//				else {
//					System.out.print("  ");
//				}
//				
//			}
//			System.out.println();
//		}
	}
	
	// Triangle pattern
	public void trianglePat(int num, int i, int j) {
		if(i < num) {
			if(j <= i) {
				if(j <= i /*|| i == j*/) {
					System.out.print("* ");
				}else {
					System.out.print("  ");
				}
				trianglePat(num, i, ++j);
			}else {
				System.out.println();
				trianglePat(num, ++i, 0);
			}
		}
		
	}
	
	// 1.Multiples of 4 and six
	public int multiples(int i) {
		if(i <= 100) {
			if(i % 4 == 0 && i % 6 == 0) {
				System.out.print(i+" ");
		}
		i++;
		multiples(i);
	}

//			for(int i=1; i <= 100; i++) {
//				if(i % 4 == 0 && i % 6 == 0){
//					System.out.println(i);
//				}
//			}
		return i;
	}
		
	// 2.Sum of even digits in a number
	public int sumOfEven(int num, int sum) {
		if(num != 0) {
			int rem = num % 10;
			if(rem % 2 == 0) {
				sum += rem;
			}
			return sumOfEven(num /= 10, sum);
		}
			
//			for(int num = s.nextInt(); num > 1; num /= 10) {
//				int rem = num % 10;
//				if(rem % 2 == 0) {
//					sum += rem;
//				}
//			}
		return sum;
	}
		
	// 3.Product of all numbers in a given input
	public int oddProduct(int num, int product) {
		if(num != 0) {
			int rem = num % 10;
			if(rem % 2 != 0) {
				product *= rem;
			}
			return oddProduct(num /= 10, product);
		}
//		while(num != 0) {
//			int rem = num % 10;
//			if(rem % 2 != 0) {
//				product *= rem;
//			}
//			num /= 10;
//		}
//		System.out.print("Product of odd numbers : ");
		return product;
	}	
		
	// 4.Factor of a given number
	public void factor(int num, int i) {
		
		if(num >= i) {
			if(num % i == 0) {
				System.out.print(i+" ");
			}
			factor(num, ++i);
		}
		
//		for(int i=1; i <= num; i++) {
//			if(num % i == 0) {
//				System.out.print(i+" ");
//			}
//		}
		
	}
		
		
	// 5.Factorial of given number
	public long factorial(int num, long fact, int count) {
		
		if(count <= num) {
			fact = fact * count;
			
			return factorial(num, fact, ++count);
		}
		
		return fact;
//		for(long i=1; i <= num ; i++) {
//			fact = fact * i;
//		}
//		System.out.println("Factorial of "+num+" is "+fact);
	}
		
	// 6.Sum of the input
	public int sumOfInput(int num, int sum) {
		
		if(num != 0) {
			int rem = num % 10;
			sum += rem;
			
			return sumOfInput(num / 10, sum);
		}
		
//		while(num != 0) {
//			rem = num % 10;
//			sum += rem;
//			num /= 10;
//		}
		return sum;
	}
	
	// 7.Palindrome using recursion
	public int isPalindrome(int num, int sum) {
		if(num != 0) {
			int rem = num % 10;
			sum = sum * 10 + rem;
//			System.out.println(sum);
			return isPalindrome(num / 10, sum);
		}else {
			return sum;
		}
		
		
	}
	
	// Perfect number
	public int perfectNum(int n, int sum, int div) {
			
		if(div < n) {
			if(n % div == 0) {
				sum += div;
//				System.out.println(div);
				return perfectNum(n, sum, ++div);
			}else {
				return perfectNum(n, sum, ++div);
			}
			}else {
				return sum;
		}
			
	}
	
	
	// Strong number
	public boolean strongNum(int n, int sum, int temp) {
			
		if(n > 0) {
			int rem = n % 10;
			sum += factorial(rem, 1, 1);
				return strongNum(n /= 10, sum, temp);
		}
			
		return sum == temp;
	}
	
		
	// Calculate nth fibonacci number
	public int nthFibonacci(int n, int a, int b, int temp) {
			
		if(b == n) {
			System.out.println("]");
		}else if(b < n) {
			System.out.print(", ");
			temp = b;
			b += a;
			a = temp;
			System.out.print(b);
			return nthFibonacci(n, a, b, temp);
				
		}
		return b;
	}
	
	
	// Sum of numbers from 1 to n
	public int sumOf(int n, int sum) {
		if(n > 0) {
			sum += n;
//			System.out.println(sum);
			return sumOf(n - 1, sum);
		}
		return sum;
	}
	
		
	
}
