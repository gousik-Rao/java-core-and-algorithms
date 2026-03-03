package pack.java2;


public class Strings {

	public static void main(String[] args) {
//		char ch = 'A';
//		double d = 45.697885;
//		
//		// Pretty printing
//		// Format specifiers are used as place holders and replaced with he values which are specified in the order
//		System.out.printf("Hello %c%c%c%c%c%c%n", 71,111,85,115,73,7500); // char datatypes will be stored in the memory as unicode
//		
//		System.out.println(ch);
//
//		Strings st = new Strings();
//		String str = new String();
//		System.out.println(str);
//		System.out.println(st);
//		
//		
//		System.out.printf("Number: %.2f%n", d); // It gives only 2 numbers after the decimal point
//		System.out.println(10 + 20 + " Hello " + 20 + 10 + 10 / 2 );
	
		
		// This is inefficient as each time the loop runs,
		// it creates a new string object and concatenates the old string with the new character every time the loop runs
		String st = "";
		for(int i = 0; i < 26; i++) {
			char ch = (char) ('a' + i);
			
			st = st + ch;
		}
		System.out.println(st);
		
	}
	
}







































