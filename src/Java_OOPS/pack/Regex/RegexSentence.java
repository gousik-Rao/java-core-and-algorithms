package pack.Regex;

import java.util.regex.*;

public class RegexSentence {
	public static void main(String[] mndbf) {
		String str = "Tamil is the oldest language in the world";
		
//		^ symbol is used to check whether the pattern is the first in the given string
//		^ is also called "caret" symbol
		
//		$ symbol checks whether the specified pattern is the last in the given string
		
//		| symbol used to check whether any one character among 2 is present in the string
		
		Pattern p = Pattern.compile("T|a");
		Matcher m = p.matcher(str);
		
		while(m.find()) {
			System.out.println(m.group() + " starts @ " + m.start());
//					+ "\nEnds @ " + m.end());
		}
	}
}
