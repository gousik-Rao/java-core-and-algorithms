package pack.FullStack.BasicProblems;

import java.util.Scanner;

public class Problems1 {
	static Scanner s = new Scanner(System.in);
	public static void main(String[] arg) {
		
		Problems1 p = new Problems1();
		
//		p.multiples();
		
//		System.out.println(p.sumOfEven());
		System.out.println(p.oddProduct());
//		p.factor();
//		p.factorial();
//		p.sumOfInput();
		
	}
	
	
	// 1.Multiples of 4 and six
	public void multiples() {
		for(int i=1; i <= 100; i++) {
			if(i % 4 == 0 && i % 6 == 0){
				System.out.println(i);
			}
		}
		
	}
	
	// 2.Sum of even digits in a number
	public int sumOfEven() {
		System.out.println("Enter a number : ");
		
		int sum = 0;
		for(int num = s.nextInt(); num > 1; num /= 10) {
			int rem = num % 10;
			if(rem % 2 == 0) {
				sum += rem;
			}
		}
		return sum;
		
	}
	
	// 3.Product of all numbers in a given input
	public int oddProduct() {
		System.out.println("Enter a number : ");
		int num = s.nextInt();
		int product = 1;
		while(num != 0) {
			int rem = num % 10;
			if(rem % 2 != 0) {
				product *= rem;
			}
			num /= 10;
		}
		System.out.print("Product of odd numbers : ");
		return product;
	}
	
	// 4.Factor of a given number
	public void factor() {
		System.out.print("Enter a number : ");
		int num = s.nextInt();
		System.out.println("Factors of "+num+" are :");
		for(int i=1; i <= num; i++) {
			if(num % i == 0) {
				System.out.print(i+" ");
			}
		}
		
	}
	
	
	// 5.Factorial of given number
	public void factorial() {
		System.out.println("Enter a number : ");
		long fact = 1, num = s.nextInt();
		for(long i=1; i <= num ; i++) {
			fact = fact * i;
		}
		System.out.println("Factorial of "+num+" is "+fact);
	}
	
	// 6.Sum of the input
	public void sumOfInput() {
		System.out.println("Enter a number : ");
		int num = s.nextInt(), sum = 0;
		while(num != 0) {
			int rem = num % 10;
			sum += rem;
			num /= 10;
		}
		
		System.out.println("Sum of the digits of the number : "+sum);
	}
	
	
}
