package pack.FullStack.Advanced.Strings;

public class StringBuffers {
	public static void main(String[] arg) {
		// It is introduced to overcome the defects in String, As Strings are immutable StringBuilder is mutable, StringBuffers are Synchronous so it will be slower 
		// Compared to StringBuilder
		
		// Converting string to StringBuffer
				String c = "Malayalam";
				StringBuffer sbr = new StringBuffer(c); // String is converted to StringBuffer 
				// It is synchromous and thread safe
				
				sbr.reverse();
				System.out.println(sbr);
				
				// Convert StringBuffer to String
				String st = sbr.toString();
				System.out.println(c.equalsIgnoreCase(st)); // Comparing 2 string irrespective of the case lower or upper
				
				
				StringBuffer sbr1 = new StringBuffer("Hello");
				System.out.println(sbr1.capacity()); // To get the capacity of the StringBuffer
				
				sbr1.append("Comparing 2 string irrespective of the case lower or upper"); // If we add any value then the capacity will get increased based on that formula
				System.out.println(sbr1);
				
				sbr1.insert(2, "HoHo"); // Used to insert string in between another string index
				System.out.println(sbr1);

//				System.out.println(sbr1.capacity()); // After we inserted the new String then the capacity will increase along with the default 16 capacity
// Note:		// Capacity will increase based on a formula : (oldcapacity * 2) + 2.
				
				sbr1.delete(4, 12); // It is used to delete characters from the specified index to the end index - 1
				System.out.println(sbr1);
				
				sbr1.replace(4, 12, "string"); // It is used to replace the characters in the specified index range -- > start index to end index - 1
				
				System.out.println(sbr1);
				StringBuffer sbr2 = new StringBuffer("");
				sbr2.ensureCapacity(50); // It is used to control the capacity increase, when we insert any character
										 // It only works after the value '34', as it is the first increment value
				
				System.out.println(sbr2.capacity());
								
				
				
//				StringBuffer sbr2 = new StringBuffer("LEO");
//				StringBuffer sbr3 = new StringBuffer("LEO");

//				System.out.println(sbr2.equals(sbr3)); // Gives false because equals() is a method in Object class, so it will only compare the reference
				// But in String class equals() method will be overriden so it compares the actual values and not the reference
				// Also hashcode(), toString(), these methods are overriden in the String class
	}
}
