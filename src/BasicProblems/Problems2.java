package pack.FullStack.BasicProblems;

import java.util.Scanner;

public class Problems2 {
	Scanner s = new Scanner(System.in);
	
	public static void main(String[] arg) {
		Problems2 ps = new Problems2();
		
//		ps.perfectNum();
//		ps.strongNum();
		ps.isPalindrome();
//		ps.isArmstrong();
//		ps.digitCount();
//		ps.xylemNumber();
		
//		int arr[] = {1,2,3};
//		int arr1[] = {1,2,3};
//		if(Arrays.equals(arr, arr1)) {
//			System.out.println("True");
//		}
//		else {
//			System.out.println("False");
//		}
		
		
	}
	
	// 1. Perfect number
	public void perfectNum() {
		System.out.print("Enter a number : ");
		int num = s.nextInt(), sum = 0;
		for(int i=1; i < num; i++) {
			if(num % i == 0) {
				sum += i;
			}
		}
		if(sum == num) {
			System.out.println(num+" is a perfect number");
		}else {
			System.out.println(num+" is not a perfect number");
		}
		
	}
	
	// 2.Strong number
	public void strongNum() {
		System.out.print("Enter a number : ");
		int num = s.nextInt(), sum = 0;
		int temp = num;
		while(num != 0) {
			int rem = num % 10, fact = 1;
			for(int j=1; j <= rem; j++) {
				fact = fact *j;
			}
			sum += fact;
			num /= 10;
		}
		System.out.println(sum);
		if(sum == temp) {
			System.out.println(temp+" is a strong number");
		}else {
			System.out.println(temp+" is not a strong number");
		}
	}
	
	// 3.Palindrome number
	public void isPalindrome() {
		System.out.println("Enter a number : ");
		int num = s.nextInt();
		int temp = num;
//		String str2 = "";
//		int digits = String.valueOf(num).length();
//		for(int i=0; i < digits; i++) {
//			int rem = temp % 10;
//			str2 += rem;
//			temp /= 10;
//			
//		}
//		int num1 = Integer.parseInt(str2);
//		System.out.println(num1);
		
		// Other method
		int num1 = 0;
		while(temp != 0) {
			int rem = temp % 10;
			num1 = num1 * 10 + rem;
			temp /= 10;
		}
		
		if(num1 == num) {
			System.out.println("Palindrome number");
		}else {
			System.out.println("Not a Palindrome number");
		}
		
		
	}

	// 4.Xylen number
	public void xylemNumber() {
		System.out.println("Enter a number : ");
		int num = s.nextInt();
		int temp = num;
		int lastDigit = num % 10;
		int firstDigit = 0, meanSum = 0 ;
		
		while(num > 0) {
			 firstDigit = num;
			 num /= 10;
		}
		
		int extremeSum = firstDigit + lastDigit;
		num = temp / 10;
		while(num >= 10){
			meanSum += num % 10;
			num /= 10;
		}
		if(extremeSum == meanSum) {
			System.out.println("Mean Sum " + meanSum+" = Extreme Sum "+extremeSum);

			System.out.println("Xylem number !");
		}else {
			System.out.println("Mean Sum " + meanSum+" != Extreme Sum "+extremeSum);

			System.out.println("Not a Xylem number (Phloem number)");
		}
	}

	// 5.Armstrong number
	public void isArmstrong() {
		System.out.print("Enter a number : ");
		int num = s.nextInt(), sum = 0;
		int temp = num;
		int digits = String.valueOf(num).length();		
		while(temp != 0) {
			int rem = temp % 10;
			sum += Math.pow(rem, digits);
			temp /= 10;
		}
		
		if(num == sum) {
			System.out.println(num+" is a Armstrong");
		}else {
			System.out.println(num+" is not a Armstrong");
		}
	}
	
	// 6. Count of digits of the input
	public void digitCount() {
		System.out.print("Enter a number : ");
		int count = 0, num = s.nextInt();
		while(num != 0) {
			num /= 10;
			count++;
		}
		System.out.println("No of digits : "+count);
	}
	
	
	
	
	
	
	
	
	
}
