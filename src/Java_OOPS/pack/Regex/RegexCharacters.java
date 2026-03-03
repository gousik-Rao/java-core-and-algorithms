package pack.Regex;

import java.util.regex.*;

public class RegexCharacters {
	public static void main(String[] nvjgmf) {
		String sentence = "abcbc1a2a3b4c5cbdaAbMcaaacbcabc";
		
//		[abc] checks whether any one character is present in the string given
//		checks either 'a' or 'b' or 'c' is present
		
//		[^ab] checks the characters except 'ab' are present in the string given
		
//		[a-z] checks if the given string contains characters from a to z
//		[A-Z] checks if the gn string contains characters from A - Z
//		[a-zA-Z] checks if the gn string contains all alphabetic characters lower or upper case
//		[0-9] checks if the gn string contains numbers from 0 to 9
//		[0-9a-zA-Z] checks if the gn string contains all the characters and the numbers
//		[^0-9a-zA-Z] checks if the string contains, special characters except the alphanumeric values
		
		Pattern p = Pattern.compile("[0-9a-zA-Z]"); 
		Matcher m = p.matcher(sentence);
		while(m.find()) {
			System.out.println(m.group() + " starts @ " + m.start());
		}
		
	}
}
