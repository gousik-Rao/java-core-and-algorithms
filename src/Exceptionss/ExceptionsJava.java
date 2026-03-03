package pack.FullStack.Advanced.Exceptionss;

import java.io.FileNotFoundException;
import java.io.FileReader;

public class ExceptionsJava {
	public ExceptionsJava(long j) {
	}

	public ExceptionsJava() {
	}
	
	@SuppressWarnings({"null","unused","resource"})
	public static void main(String[] args) {
		
		ExceptionsJava err = new ExceptionsJava();
		
		int ab = 10;
		try {
			int b = ab / 0;
			System.out.println(b);
		}catch(ArithmeticException e) { // e -> is the reference created for the ArithmeticException
//			System.out.println(e); // Prints the reference
			System.err.println("ArithmeticException");
		}
		
		System.out.println("Hello Advanced Java");
		
		
//		err.print();
//		err.print1();
		
		
		// File reader exception
		try {
			FileReader fr = new FileReader("D:/ab.txt"); // IOException
		} catch (FileNotFoundException e) {
			System.out.println("Exception handles by IOException");
		}
		
		// Null pointer exception
		try {
			String s = null;
			System.out.println(s.length());
		}catch(NullPointerException e) {
			System.out.println("NullPointerException");
		}
		
		
		// ArrayIndexOutOfBounds
		try {
			int[] a = {2,4,3,5};
			System.out.println(a[4]);
		}
		catch(ArrayIndexOutOfBoundsException e) {
			System.out.println("ArrayIndexOutOfBoundsException");
		}
		
		
		// 2 or more exceptions
//		try {
//			int[] a = new int[5];
//			a[2] = 10/2;
//			
//		}catch(ArrayIndexOutOfBoundsException e) {
//			System.out.println(e);
//		}
//		catch(ArithmeticException e) {
//			System.out.println(e);
//		}
//		catch(Exception e) {
//			err.print2(); // We can call other methods from a catch block
//			System.out.println(e);
//		}
		
		
//		 Finally block
		try {
			int[] a = new int[5];
			a[2] = 10/2;
		}catch(ArithmeticException e) {
			e.printStackTrace();
		}
		finally {
			System.out.println("Finally Block");
		}
		
		
	}
	
	
	
	
	void print2() {
		System.out.println("Exception");
	}
	
	int i = 0;
	void print() { // StackOverFlowError
		i = i + 2;
		print();
	}
	
	void print1() { // MemoryOutOfError
		ExceptionsJava ee = new ExceptionsJava(150748849990088000l * 156300000);
		
		ee.hashCode();
	}
}
