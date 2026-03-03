package pack.FullStack.BasicProblems;

import java.util.Scanner;

public class Kaprekar {
	public static void main(String[] arg) {
		Scanner s = new Scanner(System.in);
		System.out.println("Enter a number : ");
		int num = s.nextInt();
		int n=num;
		int squared = num * num, left = 0, right = 0;
		System.out.println(squared);
		
		String str = String.valueOf(squared);
		
		for(int i=str.length()/2; i <=str.length()/2; i++) {
			String leftPart = str.substring(0,i);
			String rightPart = str.substring(i);
			
			left = Integer.parseInt(leftPart);
			System.out.println(left);
			right = Integer.parseInt(rightPart);
			System.out.println(right);
		}
		System.out.println(left+right);
	
		
		
		if(n== right+left) {
			System.out.println("Kaprekar number");
		}
		else {
			System.out.println("Not a Kaprekar number !! ");
		}
		s.close();
	}
	

}
