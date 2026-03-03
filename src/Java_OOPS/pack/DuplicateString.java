package pack.FullStack.BasicAdvance.OOPS;

import java.util.*;

public class DuplicateString {
	
	public static void main(String[] jfjhd) {
		Scanner s = new Scanner(System.in);
		
		System.out.print("Enter a String: ");
		String str = s.nextLine();
		StringBuilder sb = new StringBuilder(str);
		List<Character> charh = new ArrayList<Character>();

		for(int i=0; i < sb.length(); i++) {
			for(int j = i + 1; j < sb.length(); j++) {
				if(sb.charAt(i) == ' ') {
					continue;
				}
				if(sb.charAt(i) == sb.charAt(j) && !charh.contains(sb.charAt(j))) {
					charh.add(sb.charAt(j));
					sb.deleteCharAt(j);
				}
			}
		}
		System.out.println("Duplicate characters: " + charh);
		
		s.close();
	}
}
