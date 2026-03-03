package pack.FullStack.Advanced.Strings;

import java.util.Arrays;

@SuppressWarnings("unused")
public class JavaString2 {

	public static void main(String[] agr) {
		
		// Immutable class rule
		// 1.Need to be final class
		// 2.Variables need to be private
		// 3.And no getter setter methods in that class
		
		String st1 = new String("Hello"); // It is stored in Heap as well as String Constant Pool.
	
		String st = "World".intern();
		
		
		System.out.println(st);
		st.concat("Hello");
		System.out.println(st);
		
		// When we create a string object using the new keyword, then it will get stored in the Heap area also in the String Constant Pool.
		// It will get stored in SCP using the intern() method which is called implicitly.
		
		st.hashCode();
		String str = new String("welcome ");
		String str1 = new String("Welcome");

		String t = "welcome";
		String t1 = "welcome";
		String str2 = new String("java");
	
//		System.out.println(s.equals(t));
//		System.out.println(s1.equals(t1)); // Compares only the value of object and not the reference.
//		
//		System.out.println(s1.equalsIgnoreCase(t1)); // Compares the value of the object irrespective of the cases whether upper case or lower case.
		
		String f = str; // Here intern() is used to store the string object in the SCP, explicitly
		System.out.println(f.intern() == str);
		
//		System.out.println(str1.compareTo(str2)); // It compares each character of the string and compares their ascii code and return their difference, 
//		System.out.println(str2.compareTo(str1)); // If we have same characters then it will check next character until it encounters a different character
								// compareTo() is a method of Comparable interface
	
//		System.out.println(str.toUpperCase()); // Converts to upper case
//		System.out.println(str.toLowerCase()); // Converts to lower case
		
//		System.out.println(str.charAt(1)); // Returns the character at the specified index
		
//		System.out.println(str.contains("u")); // Compares if the specified string or character is present in the string
											   // Returns a boolean value
		
//		System.out.println(str.indexOf("e")); // I gives the 1st occurred index of the specified character
//		System.out.println(str.indexOf(" ", 5)); // It checks the specified character after the given index
//		System.out.println(str.lastIndexOf("e")); // It gives the last index of the specified character

		
//		String ht = " ";
//		System.out.println(ht.length());
//		System.out.println(ht.isEmpty()); // It gives true only if the length becomes zero, it will consider blank space as character
//		System.out.println(ht.isBlank()); // It will not considers blank space as a character
		
//		System.out.println(str.startsWith("w")); // It checks whether the string starts from that specified character or string
//		System.out.println(str.startsWith("e", 1)); // It starts check from the specified index
//		System.out.println(str.endsWith("come")); // It checks if the string ends with specified string
		
		
		String h = "java is a language";
		
		// To convert a String into a String array we use split();
		String[] hr = h.split(" "); // It breaks the string for the " " which occurs in the string.
		System.out.println(Arrays.toString(hr));
		String[] hr2 = h.split(" ", 2); // It split's the string into 2  based on the " "
		System.out.println(Arrays.toString(hr2));
		
		
//		System.out.println(h.substring(10)); // Used to get the specified string from from the main string
//		System.out.println(h.substring(10, 15)); // It takes the string from the specified index 10 to 14 and not 15th index
//												 // substring() is a method in String class
//		System.out.println(h.subSequence(10, 15)); // Whereas the subSequence() is a method of the charSequence interface, so it can't be stored in a String type variable
//												   // But we can store both String and this subSequence in charSequence
//		char[] ch = h.toCharArray();
//		System.out.println(Arrays.toString(ch)); // Converts entire string into character array
		
		
//		char[] c = new char[h.length()];
//		h.getChars(10, 15, c, 0);		// To convert some of the string into character we use this
//		System.out.println(Arrays.toString(c));
		
		
		// To convert char array to String
		char ch1[] = {'j','a','v','a'};
		String sch = new String(ch1, 2, 2); // This is also possible
				/* OR */
		String pr = String.valueOf(ch1); // Converts any value into a string
//		
		System.out.println(sch);
//		System.out.println(pr);
//
//		String pr1 = String.valueOf(ch1, 2, 2); // it gets (char[], offset, count).
//		System.out.println(pr1);
		
		
		String gh = "welcome to java";
//		System.out.println(gh.codePointBefore(5)); // It takes the ASCII value of the character before the character in the specified index
//		System.out.println(gh.codePointAt(5)); // It get the ASCII value of the specified character in the index
		System.out.println(gh.codePointCount(3, 8)); // It gives the number of characters in the specified index range
		
//		System.out.println(gh.replace("e", "a")); // To replace the specified character with the given character
//		System.out.println(gh.replaceAll("[aeo]", "x")); // It replaces all the characters specified, with 'x'.
//		System.out.println(gh.replaceFirst("e", "ee")); // It replaces the first occurrence of the specified character.
//		
//		System.out.println(gh.repeat(2)); // Repeats the String fro specified times
		
		
//		String wg = "    hello java   ";
//		System.out.println(wg.trim());
//		System.out.println(wg.strip());
//		System.out.println(wg.stripLeading()); // It removes the space in the start
//		System.out.println(wg.stripTrailing()); // It removes the space in the end
		
//		byte[] b = gh.getBytes();
//		System.out.println(Arrays.toString(b)); // It converts string to the ASCII values of the specific character
//		
//		System.out.println(String.join(" hai ", "java", "C", "SQL")); // It is used to concat the first specified string with all other trailing strings
//		System.out.println(String.join("/", "16", "07", "2003"));
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}
}
