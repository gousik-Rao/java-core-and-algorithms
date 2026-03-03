package pack.FullStack.BasicProblems;

import java.util.Scanner;

public class SwitchKey {
	public static void main(String[] arg){
		Scanner s = new Scanner(System.in);
		System.out.println("Enter a character : ");
		char c = s.next().charAt(0);
		
		switch(c) {
		case 'a' -> System.out.println("Vowel 1");
		case 'e' -> System.out.println("Vowel 2");
		case 'i' -> System.out.println("Vowel 3");
		case 'o' -> System.out.println("Vowel 4");
		case 'u' -> System.out.println("Vowel 5");
		default  -> System.out.println("Not a vowel");
		}
		
		s.close();
	}
}
