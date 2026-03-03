package pack.FullStack.BasicAdvance.Exceptionss;

import java.io.*;
import java.util.*;

@SuppressWarnings("resource")
public class Problem1 {
	public static void main(String[] args) {
		Problem1 p = new Problem1();
		
//		p.integer(2);
		try {
			p.fileNotFound();
		}catch(FileNotFoundException e) {
			System.out.println(e);
		}
//		p.positiveNumbers();
//		p.fileEmpty();
//		p.stringVowel("mmmm");
		
	}
	
	// Second question
	public void integer(int a) {
		if(a % 2 != 0) {
			throw new RuntimeException(a + " is odd number");
		}
		else {
			System.out.println(a + " is even number");
		}
	}
	
	// Third question
	public void fileNotFound() throws FileNotFoundException{
			File f = new File("/home/pc/Desktop/abcd.txt");

			System.out.println(f.exists());

	}
	
	// Fourth question
	public void positiveNumbers() {
		try {
			FileReader f = new FileReader("/home/pc/Desktop/xyz.txt");
			Scanner s = new Scanner(f);
			while(s.hasNext()) {
				int num = s.nextInt();
				if(num > 0) {
					throw new InputMismatchException("Runtime Exception");
				}else {
					System.out.println("Number: " + num);
				}
			}
			
			s.close();
			f.close();
		}catch(IOException fr) {
			System.out.println(fr);
		}
	}
	
	
	// Fifth question
	public void fileEmpty() {
		try {
			FileReader f = new FileReader("/home/pc/Desktop/xyz.txt");
			Scanner s = new Scanner(f);
			if(s.hasNext()) {
				System.out.println("Not empty");
			}else {
				throw new FileNotFoundException("File Empty");
			}
		}catch(FileNotFoundException fr) {
			System.out.println(fr);
		}
	}
	
	// Sixth question
	public void stringVowel(String str) {
		char[] ch = str.toCharArray();
		int count = 0;
		for(char chr : ch) {
			switch(chr) {
			case 'a', 'e', 'i', 'o', 'u' -> {
				count += 1;
			}
			default -> {
				continue;
			}
			}
		}
		
		if(count == 0) {
			throw new InputMismatchException("No vowels present in " + str);
		}else {
			System.out.println("Vowels present in " + str);
		}

//		if(str.contains("a") || str.contains("e") || str.contains("i") || str.contains("o") || str.contains("o")) {
//			System.out.println("Vowels present");
//		}else {
//			throw new InputMismatchException("No vowels presenr");
//		}
	}
	
}


/*

1. Write a Java program that throws an exception and catch it using a try-catch block.
2. ⁠Write a Java program to create a method that takes an integer as a parameter and throws an exception if the number is odd.
3. ⁠Write a Java program to create a method that reads a file and throws an exception if the file is not found
4. ⁠Write a Java program that reads a list of numbers from a file and throws an exception if any of the numbers are positive
5. ⁠Write a Java program that reads a file and throws an exception if the file is empty.

6. ⁠Write a Java program to create a method that takes a string as input and throws an exception if the string does not contain vowels.

*/





















