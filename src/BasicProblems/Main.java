package pack.FullStack.BasicProblems;

import java.util.Scanner;

public class Main {
	
	static Scanner s = new Scanner(System.in);
	int t;
	
	// Parameterized constructor
	public Main(int t) {
		this.t = t;
	}
	
	public static void main(String[] arg) {
		Main m = new Main(7);
		
//		m.first();
//		m.second();
//		m.third();
//		m.fourth();
//		m.fifth();
//		m.sixth();
//		m.seventh();
//		m.eighthNinth();
//		m.tenth();
//		m.kaprekarNum();
//		m.tables();
//		m.isPrime();
//		m.asciiVal();
//		m.voting();
//		m.slantLine();
//		m.revSlantLine();
//		m.hollowRect();
//		m.x();
//		m.rectangleX();
//		m.topH();
//		m.centerCrossLine();
//		m.hollowX();
//		m.pattern1();
//		m.pattern2();
//		m.pattern3();
//		m.pattern4();
//		m.pattern5();
//		m.alternate();
//		m.rotateNumbers();
//		m.slantLine();
//		m.revSlantLine();
//		m.switchKey();
		
//		Multiples of 4 and 6
//		System.out.print("Multiples of 4 and six are : ");
//		rn.multiples(1);
		
		// Sum of even numbers in a input
//		System.out.print("Sum of even numbers in the given input : " + m.sumOfEven(48254, 0));
		
		// Product of odd numbers in a given input
//		System.out.print("Product of odd numbers in the given input : " + m.oddProduct(365, 1));
		
		// Factors of a given number
//		System.out.print("Enter a number : ");
//		int num2 = s.nextInt();
//		System.out.print("Factors of "+num2+" are : ");
//		m.factor(num2, 1);
		
		// Factorial of a given number
//		System.out.print("Enter a number : ");
//		int num = s.nextInt();
//		long fact = m.factorial(num, 1, 1);
//		System.out.println("Factorial of "+num+" is "+fact);
		
		// Sum of Input given
		System.out.println("Enter a number : ");
		int num1 = s.nextInt();
		System.out.println("Sum of the digits of the given number : " + m.sumOfInput(num1, 0));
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

//		for(int i=1; i <= 100; i++) {
//			if(i % 4 == 0 && i % 6 == 0){
//				System.out.println(i);
//			}
//		}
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
		
//		for(int num = s.nextInt(); num > 1; num /= 10) {
//			int rem = num % 10;
//			if(rem % 2 == 0) {
//				sum += rem;
//			}
//		}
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
			count++;
			
			return factorial(num,fact,count);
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
	
	// Switch key
	public void switchKey() {
		char c = s.next().charAt(0);
		
		switch(c) {
		case 'a' -> System.out.println("Vowel 1");
		case 'e' -> System.out.println("Vowel 2");
		case 'i' -> System.out.println("Vowel 3");
		case 'o' -> System.out.println("Vowel 4");
		case 'u' -> System.out.println("Vowel 5");
		default  -> System.out.println("Not a vowel");
		}
	}
	
	// First Pattern : print 1,2,3 in rows
	public void pattern1() {
		for(int i=1; i < t; i++) {
			for(int j=0; j < t; j++) {
				System.out.print(i);
			}
			System.out.println();
		}
	}
	
	// Second Pattern : print 1,2,3 in columns
	public void pattern2() {
		for(int i=1; i < t; i++) {
			for(int j=1; j < t; j++) {
				System.out.print(j);
				
			}
			System.out.println();
		}
	}
	
	// Third Pattern : print 1, 2, 3 in columns but in triangle shape
	public void pattern3() {
		for(int i=1; i <= t; i++) {
			for(int j=1; j < i; j++) {
				System.out.print(j);
			}
			System.out.println();
		}
	}
	
	
	// Fourth pattern : print 1, 2, 3 in diagnols
	public void pattern4() {
		for(int i=1; i < t-1; i++) {
			for(int j=0; j < t; j++) {
				if(i+j == t - 1 || i == j) {
					System.out.print(i+" ");
				}else {
					System.out.print("  ");
				}
				
			}
			System.out.println();
		}
	}
	
	// Fifth pattern : print A at the main diagnol
	public void pattern5() {
		for(int i=1; i <= t; i++) {
			for(int j=1; j <= t; j++) {
				if(i == j) {
					System.out.print("A ");
				}else {
					System.out.print(i+ " ");
				}
			}
			System.out.println();
		}
	}
	
	
	// Sixth Pattern print alternate values 1 A 3 $ 5 ...
	public void alternate() {
		char ch = 'A';
		for(int i=1; i < t; i++) {
			for(int j = 1; j < t; j++) {
				if(j % 2 == 0 && i % 2 != 0) {
					System.out.print(ch + " ");
				}else if(i % 2 == 0 && j % 2 != 0){
					System.out.print(ch + " ");
				}else {
					System.out.print(j + " ");
				}
				ch++;
			}
			System.out.println();
			ch = 'A';
		}
	}
	
	// Pattern for rotating the numbers
	public void rotateNumbers() {
		String str = "12345";
		for(int i=0; i < str.length()-1; i++) {
			System.out.println(str);
			str = str.substring(1) + str.charAt(0);
		}
	}
	
	// Slant line
	public void slantLine() {
		for(int i=0; i < t; i++) {
			for(int j=0; j <= i; j++) {
				if(i == j) {
					System.out.print("*");
				}
				else {
					System.out.print("  ");
				}
				
			}
			System.out.println();
		}
	}
		
	// Reverse slant line
	public void revSlantLine() {
		for(int i=0; i < t; i++) {
			for(int j=0; j <= t; j++) {
				if(i+j == t-1) {
					System.out.print("*");
				}
				else {
					System.out.print("  ");
				}
			}
			System.out.println();
		}
	}
		
	// Hollow Rectangle
	public void hollowRect() {
		for(int i=0; i < t; i++) {
			for(int j=0; j < t ; j++) {
				if(i == 0 || i == t - 1) {
					System.out.print("*");
				}else if(j == 0 || j == t - 1){
					System.out.print("*");
				}
				else {
					System.out.print(" ");
				}
			}
			System.out.println();
		}
	}
		
	// X - pattern
	public void x(){
		for(int i=0; i < t ; i++) {
			for(int j=0; j < t; j++) {
				
				if(i+j == t-1 || i == j) {
					System.out.print("*");
				}else {
					System.out.print(" ");
				}
				
			}
			System.out.println();
		}
			
	}
		
	// X within a rectangle
	public void rectangleX() {
		for(int i=0; i < t; i++) {
			for(int j=0; j < t; j++) {
				if(i+j == t-1 || i == j || i == 0 || i == t-1 || j == 0 || j == t-1) {
					System.out.print("* ");
				}else {
					System.out.print("  ");
				}
			}
			System.out.println();
		}
	}
		
	// Top hollow pattern
	public void topH() {
		for(int i=0; i < t; i++) {
			for(int j=0; j < t; j++) {
					if(i >= j || j+i >= t-1) {
					System.out.print("* ");
				}

				else {
					System.out.print("  ");
				}

			}
			System.out.println();
		}			
	}
		
	// Center line separate
	public void centerCrossLine() {
		for(int i=0; i < t; i++) {
			for(int j=0; j < t; j++) {
				if(i == j || i+j == t-1|| j == 0 || j == t-1) {
					System.out.print("*");
				}
				else {
					System.out.print(" ");
				}
			}
			System.out.println();
		}
	}
		
		
	// Hollow X in a rectangle
	public void hollowX() {
		for(int i=0; i < t; i++) {
			for(int j=0; j < t; j++) {
				if(i != j && t-1 != i+j) {
					System.out.print("*");
				}
				else {
					System.out.print(" ");
				}

			}
			System.out.println();
		}
			
	}
	
	// Voting problem
	public void voting() {
		System.out.print("Enter your age : ");
		int a = s.nextInt();
		
		if(a >= 18) {
			System.out.println("You are Eligible for voting");
		}
		else if(a <= 0){
			System.out.println("Enter valid age !!");
		}else if(a < 18) {
			System.out.println("You are not eligible for voting");
		}
		else {
			System.out.print("Error");
		}
		
		s.close();
	}
	
	// Tables
	public void tables() {
		System.out.println("Enter a number : ");
		int num = s.nextInt();
		
		for(int i=1; i <= 10; i++) {
			int table = num * i;
			System.out.println(i+" x "+num+" = "+table);
		}
		
	}
	
	
	// Prime number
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
	
	// Ascii value problem
	public void asciiVal() {

		for(int c=90; c >= 65; c--) {
			System.out.println((char)c +" ASCII value : "+c);

		}
		 
	 }
	
	// Kaprekar's number
	public void kaprekarNum() {
		
		System.out.println("Enter a number : ");
		int num = s.nextInt();
		int squared = num * num, left = 0, right = 0;
	
		String str = String.valueOf(squared);
	
		for(int i=1; i < str.length(); i++) {
			String leftPart = str.substring(0, i);
			String rightPart = str.substring(i);
		
			left = Integer.parseInt(leftPart);
			right = Integer.parseInt(rightPart);

		}
		
		if(num == right+left) {
			System.out.println("Kaprekar number");
		}
		else {
			System.out.println("Not a Kaprekar number !! ");
		}
		s.close();
	}
	
//	1. A company decided to give bonus of 5% to employee if his/her year of service is more than 5 years. Ask user for their salary and year of service and print the net bonus amount.
	public void first() {
		System.out.print("Enter Salary : ");
		int salary = s.nextInt();
		System.out.print("Enter experience in years : ");
		int exp = s.nextInt();
		
		if(exp > 5) {
			double bonus = salary * 5 / 100;
			System.out.println("Bonus "+bonus+" Awarded");
		}else {
			System.out.println("Requirements not met");
		}
	}
	
//	2.Take values of length and breadth of a rectangle from user and check if it is square or not.
	public void second() {
		System.out.print("Enter Length and Breadth :");
		int length = s.nextInt();
		int breadth = s.nextInt();
		
		if(length < 0 || breadth < 0) {
			System.out.println("Enter valid Length or breadth");
		}else if(length == breadth) {
			System.out.println("It is a Square");
		}
		else {
			System.out.println("It is a Rectangle");
		}
	}
	
//	3.Take two int values from user and print greatest among them.
	public void third() {
		System.out.print("Enter 2 numbers : ");
		int a = s.nextInt();
		int b = s.nextInt();
		
		if(a > b) {
			System.out.println(a+" is the greater value");
		}
		else if(a == b) {
			System.out.println("Both values are equal");
		}
		else {
			System.out.println(b+" is the greater value");
		}
	}
	
//	4.A shop will give discount of 10% if the cost of purchased quantity is more than 1000. Ask user for quantity Suppose, one unit will cost 100. Judge and print total cost for user.
	public void fourth() {
		System.out.println("Enter Quantity : ");
		int quantity = s.nextInt();
		int cost = quantity * 100;
		System.out.println("Cost : "+cost);
		int discount = 0;
		if(cost > 1000) {
			discount = cost * 10/100;
		}
		cost -= discount;
		System.out.println("Discount 10% from cost : "+discount);
		System.out.println("Final cost : "+cost);
	}
	
//	5.A school has following rules for grading system:
//	a. Below 25 - F
//	b. 25 to 45 - E
//	c. 45 to 50 - D
//	d. 50 to 60 - C
//	e. 60 to 80 - B
//	f. Above 80 - A
//	Ask user to enter marks and print the corresponding grade.
	public void fifth() {
		System.out.print("Enter your mark : ");
		int mark = s.nextInt();
		
		if(mark < 0 || mark > 100) {
			System.out.println("Enter valid mark !!");
		}else if(mark < 25) {
			System.out.println("F");
		}else if(mark >= 25 && mark < 45) {
			System.out.println("E");
		}else if(mark >= 45 && mark < 50) {
			System.out.println("D");
		}else if(mark >= 50 && mark < 60) {
			System.out.println("C");
		}else if(mark >= 60 && mark <= 80) {
			System.out.println("B");
		}else if(mark > 80) {
			System.out.println("A");
		}
	}
	
//	6.Take input of age of 3 people by user and determine oldest and youngest among them.
	
	public void sixth() {
		System.out.println("Enter 3 ages : ");
		int age1 = s.nextInt();
		int age2 = s.nextInt();
		int age3 = s.nextInt();
		int oldest = 0, youngest = 0;
		if(age1 < 0 || age2 < 0 || age3 < 0) {
			System.out.println("Enter valid ages !!!");
		}else {
			if( age1 < age2) {
				oldest = age2;
				youngest = age1;
			}
			else {
				oldest = age1;
				youngest = age2;
			}
			if(oldest < age3) {
				oldest = age3;
			}
			if(youngest > age3) {
				youngest = age3;
			}
			System.out.println("Oldest age is "+ oldest +" and youngest age is "+ youngest);

		}
	}
	
//	7.Write a program to print absolute vlaue of a number entered by user.
//	 E.g.-
//	INPUT: 1        OUTPUT: 1
//	INPUT: -1        OUTPUT: 1
	public void seventh() {
		System.out.print("Enter a number : ");
		int num1 = s.nextInt();
		int num2 = Math.abs(num1);
		
		System.out.println("Absolute value : "+num2);
	}

//	8.A student will not be allowed to sit in exam if his/her attendence is less than 75%.
//	Take following input from user
//	Number of classes held
//	Number of classes attended.
//	And print percentage of class attended
//	Is student is allowed to sit in exam or not.

//	9.Modify the above question to allow student to sit if he/she has medical cause. Ask user if he/she has medical cause or not ( 'Y' or 'N' ) and print accordingly.
//	#Hint only
//	#Do it yourself
	
	public void eighthNinth() {
		System.out.print("Enter no.of classes held : ");
		double classHeld = s.nextInt();
		System.out.print("Enter no.of classes attended : ");
		double classAttended = s.nextInt();
		System.out.print("If the student has medical cause : ");
		String str = s.next();
		char medic = str.charAt(0);
		double attendPercent = (classAttended / classHeld) *100;
		System.out.println("Attendence percentage " + attendPercent);
		if( attendPercent >= 75) {
			System.out.println("Allowed to write the exam");
		}else if(attendPercent < 75 && (medic == 'y' || medic == 'Y')) {
			System.out.println("Allowed to write the exam with special medical permission");
		}else if(attendPercent < 75 && (medic == 'n' || medic == 'N')) {
			
			System.out.println("Not allowed to write the exam");
		}
		else {
			System.out.print("Error");
		}
	}
	
	
//	10.Ask user to enter age, sex ( M or F ), marital status ( Y or N ) and then using following rules print their place of service.
//	if employee is female, then she will work only in urban areas.
//	if employee is a male and age is in between 20 to 40 then he may work in anywhere
//	if employee is male and age is in between 40 t0 60 then he will work in urban areas only.
//	And any other input of age should print.
	public void tenth() {
		System.out.print("Enter age : ");
		int age = s.nextInt();
		System.out.print("Enter Gender : ");
		String inpt = s.next();
		char gender = inpt.charAt(0);
//		System.out.print("Married : ");
//		String input = s.next();
//		char marr = input.charAt(0);
		
		if(gender == 'f' || gender == 'F') {
			System.out.println("Works only in urban areas");
		}else if( (gender == 'M' || gender == 'm') && age >= 20 && age <= 40) {
			System.out.println("He may work anywhere");
		}else if((gender == 'M' || gender == 'm') && age > 40 && age <= 60) {
			System.out.println("Works only in urban areas");
		}
		else {
			System.out.println("Error");
		}
		
	}
	
	
}
