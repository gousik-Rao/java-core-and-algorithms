package pack.FullStack.Advanced.Strings;

import java.util.Scanner;

public class FirstLetter {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		
		FirstLetter fl = new FirstLetter();
		System.out.println("String!!");
		System.out.println(fl.name(scan.next(), scan.next(), scan.next()));
		
		scan.close();
	}
	
	String name(String fName, String lName, String mName) {
		String f = String .valueOf(fName.toUpperCase().charAt(0));
		String l = String .valueOf(lName.toUpperCase().charAt(0));
		
		String midName = mName.replace(mName.charAt(0), mName.toUpperCase().charAt(0));
		
		return f.concat(".").concat(l + ".").concat(midName);
	}
}
