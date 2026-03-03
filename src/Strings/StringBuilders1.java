package pack.java2;

public class StringBuilders {
	public static void main(String[] arg) {
		StringBuilder st = new StringBuilder();
		for(int i = 0; i < 26; i++) {
			char ch = (char) ('a' + i);
			
			st.append(ch);
		}
		System.out.println(st.toString());
		
		st.insert(2, "xxx"); // Where '2' is the offset.
		System.out.println(st);
		
		st.replace(2, 4, "r"); // replaces the characters in the specified range
		
		st.delete(2, 4); // Where 2 is the start and 6 is the end where it goes till 5 only.
		System.out.println(st);
		
		System.out.println(st.capacity()); // It gives the capacity of the StringBuilder,
										   // formula: (oldCapacity * 2) + 1, based on this it increases the capacity
		
		st.ensureCapacity(30);
		System.out.println(st.capacity());
		
		
		String s = "aaaabbccdddd";
		StringBuilder str = new StringBuilder(s);

		// This one removes the 2 consecutive same elements and returns the single elements
		int i = 0;
		while(!str.isEmpty()) {
			if(i == str.length() - 1) {
				break;
			}
			if(str.charAt(i) == str.charAt(i + 1)) {
				str.delete(i, i+2);
				i = 0;
				continue;
			}
			i ++;
		}
		
		if(str.toString().isEmpty()) {
			System.out.println("Empty String");
		}else {
			System.out.println(str.toString());

		}
		
	}
}
