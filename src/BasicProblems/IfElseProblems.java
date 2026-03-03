
package pack.FullStack.BasicProblems;

import java.util.Scanner;

public class IfElseProblems {
	Scanner s = new Scanner(System.in);

	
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
	
	public static void main(String[] arg) {
		IfElseProblems p = new IfElseProblems();
		
//		p.first();
//		p.second();
//		p.third();
//		p.fourth();
//		p.fifth();
//		p.sixth();
//		p.seventh();
		p.eighthNinth();
//		p.tenth();
	}
	
	
	
	
	
	
	

}
