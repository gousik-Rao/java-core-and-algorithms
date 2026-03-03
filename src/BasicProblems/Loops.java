package pack.FullStack.BasicProblems;

import java.util.Scanner;

public class Loops {
	static Scanner s = new Scanner(System.in);

	static public void main(String[] arg) {
		
		Loops l = new Loops();
		
		
//		l.tables();
//		l.isPrime();
		l.asciiVal();
		
//		System.out.println((int)'Z');
	}
	
	public void tables() {
		System.out.println("Enter a number : ");
		int num = s.nextInt();
		
		for(int i=1; i <= 10; i++) {
			int table = num * i;
			System.out.println(i+" x "+num+" = "+table);
		}
		
	}
	
	public void isPrime() {
		System.out.println("Enter a number to check if it is prime or not : ");
		int number = s.nextInt();
		if(number == 0 || number == 1) {
			System.out.println("Neither Prime ! Nor Composite");

		}
		else {
			int c = 0;
			for(int i=2; i < number; i++) {
				if(number % i == 0) {
					c++;
				}
			}
			if(c == 0) {
				System.out.println("Prime number");
			}
			else {
				System.out.println("Not a prime number");
			}
		}
		
	}
	
	public void asciiVal() {

		for(int c=90; c >= 65; c--) {
			System.out.println((char)c +" ASCII value : "+c);

		}
		 
	 }
	
	
	
	
	
	

}
