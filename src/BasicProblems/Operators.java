package pack.FullStack.BasicProblems;

import java.util.Scanner;

public class Operators {
	public static void main(String[] arg) {
		Scanner s = new Scanner(System.in);
		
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
}
