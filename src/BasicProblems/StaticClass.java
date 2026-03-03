package pack.FullStack.BasicProblems;

import java.util.Arrays;

public class StaticClass {
	
	static int a = 10; // Single-Line 
	
	static {
		int a = 20;
		System.out.println("A = "+a);
	}
	
	static public void main(String[] arg) {
		System.out.println(Arrays.toString(arg));
		System.out.println("Main method");
	}
	
	static int m1(int a) {
		System.out.println("A = "+a);
		return 0;
	}
	
	static {
		System.out.println("A = " + m1(a));
	}
	
	static {
		String[] str = {"Hello"+" World"};
		main(str);
	}
	
}
