package pack.FullStack.Advanced.Exceptionss;

import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class Exceptions2 {
	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		int a = s.nextInt();
		int b = s.nextInt();

		// Arithmetic exception
		try {
			int c = a / b; // May give arithmetic exception
			System.out.println("Value: " + c);

		}catch(RuntimeException e) {
			System.out.println(e);
		}
		
		
		// IOException
		try {
			FileReader f = new FileReader("D:/abc.txt");
			System.out.println("Loading....");
			f.close();
		}catch(IOException e) {
			System.out.println(e);
		}

		
		// SQLException in JDBC
		
		
		// Class not found exception
		try {
			Class.forName("java.utl.String");
			System.out.println("Class found");
		}catch(ClassNotFoundException e) {
			System.out.println(e);
		}
		
		// Null pointer exception
		String str = "";
		try{
		System.out.println(str.length());
		}catch(NullPointerException e){
		System.out.println(e);
		}
		
		
		// IndexOutOfBoundsException
		
		
		// NumberFormatException
		String st = "9";

		try {
			Integer i = Integer.valueOf(st); // It retursn Integer and not int.
			System.out.println(i);

			
		}catch(NumberFormatException e) {
			System.out.println(e);
		}
		
		try {
			int abc = Integer.parseInt(st); // It returns int.
			System.out.println(abc);
		}catch(NumberFormatException e) {
			System.out.println(e);
		}
		
		
		
		s.close();
	}
}
