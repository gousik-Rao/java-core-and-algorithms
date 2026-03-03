package pack.FullStack.BasicAdvance.OOPS;

import java.util.Arrays;

public class Inheritence {

	int a;
	static String b;
	
	static {
		System.out.println("Static Initializer");
	}
	
	{
		System.out.println("Non-Static Block runs when constructor is called");
	}
	
	
	public Inheritence(int a) {
		this.a = a;
	}
	
	public Inheritence(String b) {
		Inheritence.b = b;
		System.out.println("Inheritence Constructor");
	}
	
	public static void main(String[] arg) {
//		Inheritence ir = new Inheritence("World");
		System.out.println("Main method");
		System.out.println(Arrays.toString(arg));
	}
	
}
