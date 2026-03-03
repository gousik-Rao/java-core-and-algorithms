package pack.FullStack.Advanced.Strings;

public class JavaString3 {
	
	// Main method
	public static void main(String[] args) {
		JavaString3 js = new JavaString3();
		
//		js.isPalindrome();
		js.swapping();
		
	}
	
	
	// Palindrome check
	void isPalindrome() {
		String s = "Hello Java";
		String reverse = "";
		for(int i = s.length() - 1; i >= 0; i--) {
			char ch = s.charAt(i);
			reverse += String.valueOf(ch);
		}
		System.out.println(reverse);
		
		if(s.equals(reverse)) {
			System.out.println(s + " is a Palindrome");
		}else {
			System.out.println(s + " is not a Palindrome");
		}
	}
	
	// Swapping of strings
	void swapping() {
		String t = "Hello";
		String t1 = "World";
		
		System.out.println(t + " " + t1);
		
		t = t + t1; // welcomejava
		t1 = t.substring(0, t.length() - t1.length());
		t = t.substring(t1.length());
		
		System.out.println(t + " " + t1);
	}
	
}
