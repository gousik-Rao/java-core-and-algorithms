package pack.FullStack.Advanced.Strings;

import java.lang.constant.Constable;
import java.lang.constant.ConstantDesc;
import java.util.Arrays;

import pack.FullStack.BasicAdvance.OOPS.Abstraction;

@SuppressWarnings({ "preview", "unused" })
public class JavaString extends Abstraction{
	// Can we perform "Shadowing" for main methods since they are static can we perform ? lets break it down
	// String class implements [Serializable, Comparable<String>, CharSequence, Constable, ConstantDesc] these interfaces
	static public void main(String[] arg) {
		
		// String is a final class
		// So we can't use setter methods
		// Variables are private
		// Final class is immutable
		String js = new String("Hello");
		js.toString();
		// Java 22's new preview features
		
		int _ = 10; // Blank variable or variable without a name (_)
		System.out.println(STR."\{js} World"); // String templates
		// Java files can now be directly executed without performing javac command explicitly.
		
		
//		System.out.println(js); // toString method is automatically overridden from the Object class
		
		int[] arr = new int[10];
//		System.out.println(Arrays.toString(arr)); // Here we need to explicitly call the toString method from the Object class 

		// Stored in string pool in the heap
		String a = "Hello World";
		String b = "Hellboy";
		
		// Stored outside the "string pool" in the heap
		String ar = new String("Hello World");
		String srr = new String("Hello World");
		
		// In java if a + operator is used before a string literal, it performs arithmetic operations, whereas if + is available after a string literal,
		// then it will only performs concatenation operation, no matter if other operators present the + will perform only concatenation operation after a string literal,
		// Also we can't use ' - ' operator after a string literal.
//		System.out.println(10-20 + " Hello " + 20 * 10 * 25 * 10 / 2 * 98 * 94 / 23 + 23);
		
		// Compares the reference of the variables
		System.out.println(srr == ar);
		System.out.println(a == b);
		
		// Compares the actual objects of the reference variables
		System.out.println(srr.equals(ar));
		System.out.println();
		System.out.println(a);
		
		System.out.println(a.charAt(0));
		System.out.println(a.contains("W"));
		System.out.println(a.contains("a"));
		System.out.println(a.toLowerCase());
		System.out.println(a.toUpperCase());
		System.out.println(a.startsWith("H"));
		System.out.println(a.endsWith("l"));
		System.out.println(a.isEmpty());
		System.out.println(a.trim());
		System.out.println(a.replace("Hello", "Vanakam")); // It will replace the specified characters with the other one, but it will not change the original, but creates a new string object
		System.out.println(a.concat(" "+b)); 
		System.out.println(Arrays.toString(a.split("o", 1))); //   
		System.out.println();

		System.out.println(a.compareTo(b));	// It returns positive value if the ascii value of the 1st character of 1st String is greater than the second character in the second string, if smaller returns negative value
		System.out.println(a.compareToIgnoreCase(b)); // Compares first value of 2 strings irrespective of the upper or lower case
		System.out.println(a.equals(b));
		System.out.println(a.equalsIgnoreCase(ar)); // This compares the object value without comparing if it is lowercase or uppercase, unlike the equals() method
		System.out.println(a.startsWith("o", 4)); // Checks if the variable is present in the index, if it is present in that index then returns true, else returns false,
		// Also if we didn't specify the index then it will start from the 0th index
		
		System.out.println(a.startsWith("World")); // I doesnot starts with World ate the index 0 so it gives false
		
		// Please explain chatGPT
		System.out.println(a.indexOf("Hello"));
		System.out.println(a.indexOf("Hello", 1));
		System.out.println(a.lastIndexOf("World"));

		System.out.println(a.substring(0, 4)); // To take specific set characters from a string
		System.out.println(a.replace("Hello", "Hell")); // To replace the value with the given value
		
		System.out.println(a.hashCode()); // Displays the hashcode for the string, which is used to match the reference with the value.
		System.out.println(srr.hashCode()); // 
		
		byte by[] = a.getBytes(); // To get the ascii value of each character
		System.out.println(Arrays.toString(by));
		
		System.out.println(String.join("Hell", "Are")); // ??
		
		System.out.println(a.replace("o", "x")); // Replaces one character in a string
		System.out.println(a.replaceAll("[aeiouAEIOU]", "x")); // Replaces all the given value in the regex []
		System.out.println(a.replaceFirst("o", "x")); // Replaces only the first occurence of the character in the string
		
		System.out.println(String.valueOf(10)); // Converts integer value to string
		char[] ch = {'h', 'e', 'l', 'l', 'o'};
		System.out.println(String.valueOf(ch)); // We can pass a array also to this method
		String stre = new String(ch); // We can also pass array to String object created using new keyword
		System.out.println(stre);
		
		System.out.println(String.valueOf(ch, 1, 3)); // It takes character from the range and converts to string
		
		String sss = "   java Program   ";
		
		System.out.println(sss.trim());
		System.out.println(sss.strip());
		System.out.println(sss.stripLeading()); // Removes space from the starting
		System.out.println(sss.stripTrailing()); // Removes space from the end

		String hg = " ";
		System.out.println(hg.length()); // Gives the total length
		System.out.println(hg.isBlank()); // It checks the string based on the values and not the hashcode
		System.out.println(hg.isEmpty()); // It checks the string based on the hashcode, if it has a blank then it will takes its hashcode and based on that it will consider it as character
		
		System.out.println(a.codePointBefore(3));
		System.out.println(a.codePointAt(3));
		System.out.println(a.codePointCount(1, 3)); // It gives how many characters in the given range excluding the last range
		
//		String c = "  Java is a Backend and a Frontend language and java is based on scripts";	
//		System.out.println(a.concat(c));
//		System.out.println(c.replaceAll("Java", "Javascript"));
//		char[] ch = c.toCharArray(); // Converts String to character array
		
//		for(char chr : ch) {
//			System.out.print(chr + " ");
//		}
//		System.out.println("\n" + ch.length);
//		
//		System.out.println(c.toLowerCase().replaceAll("java", "Javascript"));
		
		
		
//		Abstraction js1 = new JavaString();
//		hello();
//		js1.hell();
		
		
		
		
		
		
	}
}
