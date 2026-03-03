package pack.Regex;

import java.util.regex.*;

public class RegexPredefined {
	public static void main(String[] kdmvn) {
		String sentence = "Tamil Tamilan TamilNadu$ %6^ 0@0001";
		
//		\\s checks for any space in the given string
//		\\S it checks all the non space characters in the given string
		
//		\\d it checks for numbers only in the given string
//		\\D it checks characters except numbers in the given string
		
//		\\w it checks for alphanumeric values in the string given, except the special characters
//		\\W it checks for special characters including space, except alphanumerics in the string
		
//		\\bTamil it gives where the word Tamil starts after a space
//		\\bTamil\\b it checks if the word starts and ends with the same word
//		Simply this checks and gives the word boundary
//		Tamil\\B it checks and gives the words which starts with Tamil and not ends with the same
		
//		\\GTamil it checks if the Tamil ends with the another Tamil word
//		In simple \\G checks if the previous match ends with the same regex
//		\\G is group
		
//		'.' is used to get all characters
		Pattern p = Pattern.compile("\\bTami");
		Matcher m = p.matcher(sentence);
		
		while(m.find()) {
			System.out.println(m.group() + " starts @ " + m.start());
		}
	}
}
