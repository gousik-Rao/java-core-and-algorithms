package pack.Regex;

import java.util.regex.*;
import java.util.*;


public class Regex {
	
	@SuppressWarnings("preview")
	public static void main(String[] agrjmg) throws PatternSyntaxException{
		Scanner s = new Scanner(System.in);
		System.out.println("Enter a string: ");
		String str = s.nextLine();
		
		Pattern p = Pattern.compile("bro"); // Passing the str string to the compile method of the pattern class
		Matcher m = p.matcher(str);
		
//		To get number of times the pattern occurred
		int count = 0;
		while(m.find()) {
			System.out.println(m.group() + " starts @ " + m.start()
							+ " and ends @ " + m.end());
			count ++;
		}
		System.out.println(STR."bro appeared \{count} times");
		s.close();
	}
}
