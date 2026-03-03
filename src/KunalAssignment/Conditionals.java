package KunalAssignment;

import java.util.Scanner;


public class Conditionals {
	Scanner s = new Scanner(System.in);
	
//	### Basic Java Programs
	
//	1. Area Of Circle Java Program
	public void circleArea() {
		System.out.println("Enter radius of a circle : ");
		int radius = s.nextInt();
		double pi = 3.14159;
		
		if(radius <= 0) {
			System.out.println("Enter valid value for radius");
		}else {
			double area = pi * Math.pow(radius, 2);
			System.out.println("\nArea of circle with radius " + radius + " is : " + area);
		}
	}
	
//	2. Area Of Triangle
	public void triangleArea() {
		System.out.println("Enter Breadth and Height of a triangle : ");
		int breadth = s.nextInt(); // Type casting happens
		int height = s.nextInt(); // Type casting happens int to double
		if(breadth <= 0 || height <= 0) {
			System.out.println("Enter valid values for height and breadth");
		}else {
			double area = 0.5 * breadth * height;
			System.out.println("Area of triangle with breadth "+breadth+" and height "+height+" is : "+area);
		}
	}
	
//	3. Area Of Rectangle Program 
	public void rectArea() {
		System.out.println("Enter Length and Base of a rectangle : ");
		int height = s.nextInt();
		int base = s.nextInt();
		if(height <= 0 || base <= 0) {
			System.out.println("Enter valid values for Length or Breadth");
		}else {
			int area = base * height;
			System.out.println("Area of rectangle with height "+height+" and base "+base+" is : "+area);
		}
	}
	
	
//	4. Area Of Isosceles Triangle 
	public void isoscelesTriangleArea() {
		System.out.println("Enter base and height of a triangle : ");
		double breadth = s.nextInt();
		double height = s.nextInt();
		
		double area = 0.5 * breadth * height;
		
		System.out.println("Area of triangle with height "+height+" and base "+breadth+" is : "+area);
		
	}
	
//	5. Area Of Parallelogram
	public void parallelogramArea() {
		System.out.println("Area of a Parallelogram\n");
		System.out.println("Enter height and base of a parallelogram");
		double base = s.nextDouble();
		double height = s.nextDouble();
		
		double area = base * height;
		
		System.out.println("Area of parallelogram with height "+height+" and base "+base+" is : "+area);
	}
	
//	6. Area Of Rhombus
	public void rhombusArea() {
		System.out.print("Enter length of the side and height (or 0 if unknown) : ");
		int side = s.nextInt(), height = s.nextInt();
		System.out.print("Enter length of the diagonal-1 and diagonal-2 (or 0 if unknown) : ");
		int dig1 = s.nextInt(), dig2 = s.nextInt();
		if(side > 0 && height > 0){
			double area = side * height;
			System.out.print("Area of rhombus : " + area);
		}else if(dig1 > 0 && dig2 > 0) {
			double area = 0.5 * dig1 * dig2;
			System.out.println("Area of rhombus : "+area);
		}else {
			System.out.println("Enter valid values!!");
		}
	}
	
//	7. Area Of Equilateral Triangle
	public void equiTriangle() {
		System.out.println("Enter height and base of the triangle : ");
		int height = s.nextInt(), breadth = s.nextInt();
		
		double area = height * breadth * 0.5;
		System.out.print("Area of triangle with height "+height+" and breadth "+breadth+" : "+area);
	}
	
//	8. Perimeter Of Circle
	public void circlePerim() {

		System.out.print("Enter radius of a circle : ");
		int radius = s.nextInt();
		double perimeter = 2 * 3.14159 * radius;
		System.out.print("Perimeter of a circle with radius "+radius+" is : "+perimeter);
		
	}
	
//	9. Perimeter Of Equilateral Triangle
	public void equiTriPerim() {
		System.out.print("Enter the length of the sides : ");
		int side = s.nextInt();
		double perimeter = 3 * side;
		System.out.println("Perimeter of equilateral triangle having side length "+side+" is : "+perimeter);
		
	}
	
//	10. Perimeter Of Parallelogram
	public void paralelPerim() {
		System.out.print("Enter the base and side : ");
		int b = s.nextInt(), sd = s.nextInt();
		double perimeter = 2 * (b + sd);
		System.out.println("Perimeter of parallelogram having base "+ b +" and height"+ sd +" : "+perimeter);
		
	}
	
//	11. Perimeter Of Rectangle
	public void rectPerim() {
		System.out.print("Enter the length and width : ");
		int w = s.nextInt(), l = s.nextInt();
		double perimeter = 2 * (w + l);
		System.out.println("Perimeter of reactangle having width "+ w +" and length "+ l +" : "+perimeter);
		
	}
	
//	12. Perimeter Of Square
	public void squarePerim() {
		System.out.print("Enter the length of the sides : ");
		int side = s.nextInt();
		double perimeter = 4 * side;
		System.out.println("Perimeter of square having side length "+side+" is : "+perimeter);
		
	}
	
//	13. Perimeter Of Rhombus
	public void rhombusPerim() {
		System.out.print("Enter the length of the sides : ");
		int side = s.nextInt();
		double perimeter = 4 * side;
		System.out.println("Perimeter of rhombus having side length "+side+" is : "+perimeter);
		
	}
	
//	14. Volume Of Cone 
	public void coneVolume() {
		System.out.println("Enter the radius and height : ");
		int radius = s.nextInt();
		int height = s.nextInt();
		
		double volume = (1.0/3) * Math.PI * Math.pow(radius, 2) * height;
		System.out.println("Volume of the cube : " + volume);
	}
	
//	15. Volume Of Prism
	public void prismVolume() {
		System.out.print("Enter the base area and height of the prism : ");
		double area = s.nextInt();
		double height = s.nextInt();
		
		double volume = area * height;
		
		System.out.println("Volume of the prism : "+volume);
		
	}
	
//	16. Volume Of Cylinder
	public void cylinVolume() {
		System.out.print("Enter radius and height of the cylinder : ");
		double radius = s.nextInt();
		double height = s.nextDouble();
		
		double volume = Math.PI * Math.pow(radius, 2) * height;
		System.out.println("Volume of the cylinder : "+volume);
	}
	
//	17. Volume Of Sphere
	public void sphereVolume() {
		System.out.print("Enter the radius of the sphere : ");
		int radius = s.nextInt();
		
		double volume = 4.0f/3 * Math.PI * Math.pow(radius, 3);
		
		if(radius < 0) {
			System.out.println("Enter valid radius ");
		}else {
			System.out.println("Volume of the sphere is : "+volume);
		}
	}
	
//	18. Volume Of Pyramid
	public void pyramidVolume() {
		System.out.print("Enter the base area and height of the pyramid : ");
		int baseArea = s.nextInt();
		int height = s.nextInt();
		double volume = 1.0f/3 * baseArea * height;
		
		if(baseArea <= 0 || height <= 0) {
			System.out.println("Enter valid Base Area or Height ");
		}else {
			System.out.println("Volume of the pyramid is : "+volume);
		}
	}

//	19. Curved Surface Area Of Cylinder
	public void curveCylnArea() {
		System.out.println("Enter Radius and Height of the cylinder : ");
		int r = s.nextInt();
		int h = s.nextInt();
		
		double area = 2 * Math.PI * r *(r+h);
		System.out.println("Surface area of cylinder with radius "+r+" and height "+h+" is : "+area);

	}
	
//	20. Total Surface Area Of Cube
	public void cubeTotalSurfaceArea() {
		System.out.println("Enter length of a side : ");
		int side = s.nextInt();
		
		double area = 6 * Math.pow(side, 2);
		System.out.println("Total Surface Area of Cube with side length "+side+" is : "+area);
		
	}
	
	
//	21. Fibonacci Series In Java Programs
	public void fibonacciSeries() {
		System.out.print("Enter no of terms : ");
		int num = s.nextInt();
		System.out.print("Fibonacci series for "+num+" terms : ");
		int a = 0,b = 1, temp = 0;
		System.out.print(a+" "+b+" ");
		for(int i=2; i < num; i++) {
			temp = b;
			b = a + b;
			a = temp;
			System.out.print(b+" ");
		}
	}
	
//	22. [Subtract the Product and Sum of Digits of an Integer](https://leetcode.com/problems/subtract-the-product-and-sum-of-digits-of-an-integer/)
	public void  productSum(){
		System.out.print("Enter a number : ");
		int num = s.nextInt(), sum = 0, product = 1;
		while(num != 0) {
			int rem = num % 10;
			sum += rem;
			product *= rem;
			num /= 10;
		}
		System.out.println("Sum of the digits of the number : "+sum+"\nProduct of the digits of the number : "+product);
		System.out.println("Value after the subtraction of product and sum : "+(product - sum));
		
	}
	
	
//	23. Input a number and print all the factors of that number (use loops).
	public void factors() {
		System.out.print("Enter a number : ");
		int num = s.nextInt();
		System.out.println("The factors of "+num+" are ");
		for(int i=1; i <= num; i++) {
			if(num % i == 0) {
				System.out.print(i+" ");
			}
		}
	}
	
	
//	24. Take integer inputs till the user enters 0 and print the sum of all numbers (HINT: while loop)
	public int userEnters() {
		int sum = 0, largest = Integer.MIN_VALUE;
		while(true) {
			System.out.print("Enter a number or enter 0 to terminate : ");
			int num = s.nextInt();
			if(num != 0) {
				sum += num;
				if(num > largest) {
					largest = num;
				}
			}
			else {
				break;
			}
		}
		System.out.println("\nSum of all numbers : "+sum);
		return largest;
	}
	
	
//	25. Take integer inputs till the user enters 0 and print the largest number from all.
	public void userLargestNum() {
		int large = userEnters();
		System.out.println("Largest among the entered numbers : "+large);

	}
	
	
//	26. Addition Of Two Numbers
	public void addition() {
		System.out.print("Enter 2 numbers : ");
		int num1 = s.nextInt(), num2 = s.nextInt();
		
		int sum = num1 + num2;
		System.out.println("Sum of "+num1+" and "+num2+" : "+sum);
	}
	
	
//	### Intermediate Java Programs
	
//	1. Factorial Program In Java
	public void factorial() {
		System.out.print("Enter a number : ");
		int n = s.nextInt(), fact = 1;
		if(n == 0 || n == 1) {
			System.out.println("Factorial of "+n+" is : 1");
		}
		else {
			for(int i = 2; i <= n; i++) {
				fact = fact * i;
			}
			System.out.println("Factorial of "+n+" is : "+fact);
		}
		
	}
	
//	2. Calculate Electricity Bill
	public void bill() {
		System.out.print("Enter the amount of units used : ");
		int unit = s.nextInt();
		double bill = 0;
		
		if(unit < 0) {
			System.out.println("Enter valid unit");
		}
		else if(unit <= 100 && unit > 0) {
			bill = unit * 4.50;
			System.out.println("Electricity bill : Rs."+bill);
		}else if(unit >= 101 && unit <= 300) {
			bill = unit * 6.00;
			System.out.println("Electricity bill : Rs."+bill);
		}else if(unit >= 301 && unit <= 500) {
			bill = unit * 8.00;
			System.out.println("Electricity bill : Rs."+bill);
		}
		else {
			bill = unit * 9.00;
			System.out.println("Electricity bill : Rs."+bill);
		}
	}
	
//	3. Calculate Average Of N Numbers
	public void avg() {
		System.out.print("Enter no of terms : ");
		int n = s.nextInt();
		int sum = 0;
		System.out.print("Enter "+n+" numbers : ");
		for(int i=1; i <= n; i++) {
			int numbers = s.nextInt();
			sum += numbers;
		}
		double avg = sum/n;
		System.out.println("Average of the entered "+n+" numbers : "+avg);
	}
	
//	4. Calculate Discount Of Product
	public void discountProduct() {
		System.out.print("Enter cost : ");
		int cost = s.nextInt();
		System.out.print("Enter discount percentage : ");
		double disPercent = s.nextDouble();
		
		double disCost = cost * (disPercent/100);
		double finalAmt = cost - disCost;
		
		System.out.println("\nThe cost for the product after applying "+disPercent+"% discount : "+finalAmt);
	}
	
//	5. Calculate Distance Between Two Points 
	public void distance() {
		System.out.print("Enter 'x' and 'y' coordinates for the first point : ");
		int x1 = s.nextInt(), y1 =s.nextInt();
		System.out.print("Enter 'x' and 'y' coordinates for the second point : ");
		int x2 = s.nextInt(), y2 =s.nextInt();
		
		double xDiff = x2 - x1;
		double yDiff = y2 - y1;
		
		double distance = Math.sqrt(xDiff * xDiff + yDiff * yDiff);
		System.out.println("Distance : "+distance);
	}
	
//	6. Calculate Commission Percentage
	public void commission() {
		System.out.print("Enter the total amount : ");
		int amount = s.nextInt();
		System.out.print("\nEnter the commission amount : ");
		int commission = s.nextInt();
		
		double comPercent = ((double)commission / amount) * 100;
		
		System.out.println("Commission percentage : "+comPercent+"%");
	}
	
//	7. Power In Java
	public double power(int  base, int exponent) {
//		System.out.print("Enter a base number : ");
//		int num = s.nextInt();
//		System.out.print("Enter the exponent : ");
//		int pow = s.nextInt();
//		long power = (long) Math.pow(num, pow);
//		System.out.println("Power of "+num+" is : "+power);
		
		// Using recursion
		if(exponent == 0) {
			return 1;
		}else {
			return base * power(base, exponent - 1);
		}
		
	}
	
//	8. Calculate Depreciation of Value
	public void depreciation() {
		// formula : Annual Depreciation = (Cost of Asset − Salvage Value) / Useful period
		System.out.print("Enter Actual cost of Asset : ");
		double cost = s.nextDouble();
		System.out.print("Enter useful period (In years): ");
		int years = s.nextInt();
		System.out.printf("Enter salvage value after %d years : ", years);
		double salvage = s.nextDouble();
		
		// Annual depreciation
		double ad = (cost - salvage) / years;
		System.out.println("Annual depreciation cost : "+ad);
	}

	
//	9. Calculate Batting Average
	public void battingAvg() {
		System.out.print("Enter total matches played : ");
		int matches = s.nextInt();
		System.out.print("Total number of Not outs : ");
		int no = s.nextInt();
		int outs = matches - no;
		System.out.print("Enter total runs scored : ");
		int runs = s.nextInt();
		
		double avg = (double)runs / outs ;
		System.out.println("Batting Average : "+avg);
	}
	
//	10. Calculate CGPA Java Program
	public void cgpa() {
		System.out.print("Enter your mark percentage : ");
		double mark = s.nextDouble();
		
		double cgpa = mark / 9.5;
		
		System.out.printf("CGPA of the student with mark percentage " +mark+" is : %.2f", cgpa);
		
	}
	
//	11. Compound Interest Java Program
	public void compoundIntrest() {
		System.out.print("Enter the principle amount : ");
		int p = s.nextInt();
		System.out.print("Enter Annual rate of intrest : ");
		double r = s.nextDouble();
		System.out.print("Enter no.of years for return : ");
		int t = s.nextInt();
		System.out.print("No.of times the intrest is compounded in a year : ");
		int n = s.nextInt();
		
		// formula for Total amount : P(1 + rt) **no compound is addded for the intrest in simple intrest !! and rate of intrest should be converted to decimal before calculation
		// formula for simple intrest calculation : A = (P * R * T) / 100
		
		// formula for compound intrest calculation : A = P * e^rt
		// formula for Total amount : P(1 + r/n)^(nt) * the rate of intrest need to be converted to decimal from percentage
		double base = 1 + (r/100)/n;
		double expon = n * t;
		double tmp1 = Math.pow(base, expon);
		
		double compound = p * tmp1;
		
		System.out.printf("Compound Intrest for the principle amount %d with the intrest rate %.1f percent for %d years, If the intrest compounded %d time in a year : %.2f", p, r, t, n, compound);
	}
	
//	12. Calculate Average Marks
	public void marks() {
		System.out.print("Enter your marks (or give negative value for getting the average): ");
		double sum = 0, mark = 0;
		while(true) {
			mark = s.nextInt();
			if(mark >= 0) {
				sum += mark;
			}else {
				break;
			}
		}
		System.out.printf("Average of the given marks : %.2f",sum);
	}
	
//	13. Sum Of N Numbers
	public void sumOfNum() {
		System.out.print("Enter number of terms : ");
		int terms = s.nextInt(), count = 1, sum = 0;
		System.out.print("Enter "+terms+" numbers : ");
		while(count <= terms) {
			int num = s.nextInt();
			sum += num;
			
			count++;
		}
		System.out.printf("Sum of the given numbers : %d",sum);
		
	}
	
//	14. Armstrong Number In Java
	public void isArmstrong() {
		System.out.print("Enter a number : ");
		int num = s.nextInt(), sum = 0;
		int digits = String.valueOf(num).length();
		int temp = num;
		while(temp != 0) {
			int rem = temp % 10;
			sum += Math.pow(rem, digits);
			temp /= 10;
		}
		if(num == sum) {
			System.out.println("\nAn armstrong number");

		}else {
			System.out.println("\nNot an armstrong number");
		}
		
	}
	
//	15. Find Ncr & Npr
	
	// NPR formula = n!/(n - r)!, n = total number of items, r = Number of items to be arranged
	// NCR formula = n!/r!(n-r)!, n = total number of items, r = Number of items to be arranged
	public void ncrNpr() {
		System.out.print("Enter total number of items(n) and number of items to be arranged(r) : ");
		int n = s.nextInt();
		int r = s.nextInt();
		
		// Calculation of npr
		double npr = factorial(n)/(factorial(n - r));
		// Calculation of ncr
		double ncr = factorial(n)/(factorial(r) * (factorial(n - r)));
		
		System.out.printf("NPR : %.2f and NCR : %.2f ", npr, ncr);
	}
	// Helper function
	public int factorial(int num) {
		int fact = 1;
		for(int i=1; i <= num; i++) {
			fact *= i;
		}
		return fact;
	}
	
//	16. Reverse A String In Java
	public void revString() {
		System.out.print("Enter a String : ");
		String str1 = s.nextLine()/*,str2 = ""*/;
//		for(int i = str1.length()-1; i >= 0; i--) { // Not recommended because space complexity is O(n^2)
//			str2 += str1.charAt(i);
//		}
//		System.out.printf("Reverse of the string %s : %s%n", str1, str2);
		
		// Using string builder
		StringBuilder sb = new StringBuilder();
		sb.append(str1);
		sb.reverse();
		System.out.println(sb.toString());
	}
	
//	17. Find if a number is palindrome or not 
	public void isPalindrome() {
		System.out.print("Enter a number : ");
		int num = s.nextInt(), sum = 0;
		int temp = num;
		while(temp != 0) {
			int rem = temp % 10;
			sum = sum * 10 + rem;
			temp /= 10;
		}
		if(num == sum) {
			System.out.println("Palindrome number");
		}else {
			System.out.println("Not a Palindrome number");
		}
	}

	
//	18. Future Investment Value
	public void invest() {
		
	}
	
//	19. HCF Of Two Numbers Program
	public int hcf(int a, int b) {
		int  num1 = 0, num2 = 0;
		if(a > b) {
			num1 = a;
			num2 = b;
		}else if(b > a) {
			num1 = b;
			num2 = a;
		}
		
		while(num2 > 0) {
			
			int temp = num2;
			num2 = num1 % num2;

			num1 = temp;
//			System.out.println(num1);
		}
		System.out.println("HCF of "+a+" and "+b+" is : "+num1);
		return num1;
	}
	
//	20. LCM Of Two Numbers
	public void lcm() {
		System.out.print("Enter two numbers to find their HCF and LCM : ");
		int a = s.nextInt(), b = s.nextInt();
		int numerator = Math.abs(a * b);
		int lcm = numerator / hcf(a, b);
		System.out.println("LCM of "+a+" and "+b+" is : "+lcm);
	}
	
//	21. Java Program Vowel Or Consonant 
	public void vowCons() {
		System.out.println("Enter a character to check if its a vowel or consonant : ");
		String str = s.next();
		char ch = str.toLowerCase().charAt(0);
		
		switch (ch){
		case 'a', 'e', 'i', 'o', 'u' -> System.out.println(str + " is a vowel");
		default -> System.out.printf("%s is a consonant%n", str);
		}
		
	}
	
//	22. Perfect Number In Java
	public void perfectNum() {
		System.out.print("Enter a number to check if its a perfect number : ");
		int num = s.nextInt(), sum = 0;
		for(int i=1; i <= num / 2; i++) {
			if(num % 2 == 0) {
				sum += i;
			}
		}
		if(num == sum) {
			System.out.println(num+" is a perfect number");
		}else {
			System.out.println(num+" is not a perfcet number");
		}
	}
	
//	23. Check Leap Year Or Not
	public void leapYear() {
		System.out.print("Enter the year : ");
		int year = s.nextInt();
		if(year % 400 == 0) {
			System.out.println("Leap Year");
		}else if(year % 100 != 0 && year % 4 == 0) {
			System.out.println("Leap Year");
		}else {
			System.out.println("Not a Leap Year");
		}
		
	}
	
//	24. Sum Of A Digits Of Number
	public void digitSum() {
		System.out.print("Enter a number : ");
		int num = s.nextInt(), sum = 0;
//		int digits = String.valueOf(num).length();
		while(num != 0) {
			int rem = num % 10;
			sum += rem;
			num /= 10;
		}
		System.out.println("Sum of the digits of the given number : "+sum);
	}
	
//	25. Kunal is allowed to go out with his friends only on the even days of a given month. Write a program to count the number of days he can go out in the month of August.
	public void evenDays() {
		System.out.println("Enter a month : ");
		String month = s.next().trim();
		
		switch (month.toLowerCase()) {
		case "february" -> System.out.printf("14 even days in %s", month); 
		case "april", "june", "september", "november" -> System.out.printf("15 even days in %s", month); // Months with 30 days 
		case "january", "march", "may", "july", "august", "october", "december" -> System.out.printf("15 even days in %s", month); // Months with 31 days
		default -> System.out.println("Error!!"); // If other inputs
		}
		
	}
	
	//	26. Write a program to print the sum of negative numbers, sum of positive even numbers and the sum of positive odd numbers from a list of numbers (N) entered by the user. The list terminates when the user enters a zero.
	public void sum() {
		System.out.print("Enter numbers : ");
		int negSum = 0, posEvSum = 0, posOddSum = 0;
		while(true) {
			int number = s.nextInt();
			
			if(number == 0) {
				break;
			}
			
			if(number < 0) { // sum of negative numbers
				negSum += number;
			}else if(number % 2 == 0 && number > 0) { // sum of positive even numbers
				posEvSum += number;
			}else if(number % 2 != 0 && number > 0) { // sum of positive odd numbers
				posOddSum += number;
			}else {
				System.out.println("Enter valid number!!");
			}
		}
		System.out.printf(" Sum of negative numbers : %d%n Sum of positive even numbers : %d%n Sum of positive odd numbers : %d%n", negSum, posEvSum, posOddSum);
	}
	
	// using recursion 
	public int sumRecu(int negSum, int posEvSum, int posOddSum) {
		int number = s.nextInt();
		if(number == 0) {
			return number;
		}
		
		if(number < 0) {
			negSum += number;
			return sumRecu(negSum, posEvSum, posOddSum);
		}else if(number % 2 == 0 && number > 0) {
			posEvSum += number;
			return sumRecu(negSum, posEvSum, posOddSum);
		}else if(number % 2 == 0 && number > 0) {
			posOddSum += number;
			return sumRecu(negSum, posEvSum, posOddSum);
		}else {
			System.out.println("Enter valid number!!");
			return sumRecu(negSum, posEvSum, posOddSum);
		}
		
//		return negSum +posEvSum + posOddSum;
	}
	
	// Main method
	public static void main(String[] args) {
		Conditionals cn = new Conditionals();
		
//		### Basic Java Programs
		
//		cn.circleArea();
//		cn.triangleArea();
//		cn.rectArea();
//		cn.isoscelesTriangleArea();
//		cn.parallelogramArea();
//		cn.rhombusArea();
//		cn.equiTriangle();
//		cn.circlePerim();
//		cn.equiTriPerim();
//		cn.paralelPerim();
//		cn.rectPerim();
//		cn.squarePerim();
//		cn.rhombusPerim();
//		cn.coneVolume();
//		cn.prismVolume();
//		cn.cylinVolume();
//		cn.sphereVolume();
//		cn.pyramidVolume();
//		cn.curveCylnArea();
//		cn.cubeTotalSurfaceArea();
//		cn.fibonacciSeries();
//		cn.productSum();
//		cn.factors();
//		cn.userEnters();
//		cn.userLargestNum();
//		cn.addition();
		
		// command line arguments
//		System.out.println("No. of arguments : " + args.length);
//		for(int i = 0; i < args.length; i++) {
//			System.out.println("Argument in "+i+" : "+args[i]);
//		}
		
//		### Intermediate Java Programs
		
//		cn.factorial();
//		cn.bill();
//		cn.avg();
//		cn.discountProduct();
//		cn.distance();
//		cn.commission();
//		System.out.println(cn.power(5,3));
		
//		cn.battingAvg();
//		cn.cgpa();
//		cn.compoundIntrest();
//		cn.marks();
//		cn.sumOfNum();
//		cn.isArmstrong();
//		cn.revString();
//		cn.isPalindrome();
//		cn.ncrNpr();
//		cn.perfectNum();
//		cn.vowCons();
//		cn.evenDays();
//		cn.sum();
//		System.out.print("Enter numbers : ");
//		System.out.println("Sum of negative numbers and Sum of positive even numbers and Sum of positive odd numbers : "+cn.sumRecu(0, 0, 0));
//		cn.lcm();
		cn.depreciation();
		
	}
}
