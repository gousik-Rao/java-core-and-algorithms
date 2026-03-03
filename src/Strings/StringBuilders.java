package pack.FullStack.Advanced.Strings;

public class StringBuilders {

	public static void main(String[] arg) {
		// StringBuilder is the class which is introduced to make StringBuffer Asynchronous (Supporting multi-threading) so that it improves performance
		
//		StringBuilder sb = new StringBuilder("Hello"); // It has default value of 16 bits
//		// It is Asynchronous and not thread safe
//		
//		sb.append(" World"); // It modifies the existing Hello, unlike the string which creates a new String when we concatenate
//		System.out.println(sb);
//
//		sb.insert(4, "Vanakam");
//		System.out.println(sb);
//
//		sb.delete(2, 4); // Deletes the characters in the specified indexes excluding the last index
//		System.out.println(sb);
//
//		sb.replace(2, 9, "ll"); // Replaces the characters in the specified range with the given characters
//		System.out.println(sb);
//		
//		sb.reverse();
//		System.out.println(sb);
		
		
		
		// It is similar to StringBuffer exactly, but the one difference is StringBuilder is Asynchronous so that will be faster compared to StringBuffer
		
// Note:		// Capacity will increase based on a formula : (oldcapacity * 2) + 2.

		
		
		
		// Comparing the executing time for StringBuilder and StringBuffer
		long n = 150000000l, t;
		
		StringBuffer sb2 = new StringBuffer();
		t = System.currentTimeMillis();
		System.out.println(t);
		for(long i=n; i > 0; i--) {
			sb2.append("a");
		}
		System.out.println(System.currentTimeMillis() - t);
		
		StringBuilder sb1 = new StringBuilder();
		t = System.currentTimeMillis();
		for(long i=n; i > 0; i--) {
			sb1.append("a");
		}
		System.out.println(System.currentTimeMillis() - t);
		
		
	}
}
