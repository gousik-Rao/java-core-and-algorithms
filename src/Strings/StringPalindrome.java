package pack.java2;

public class StringPalindrome {
	public static void main(String[] ook) {
		String s = "())(";
		int count = 0;

		for(int i = 0, j = s.length() - 1; i < s.length() / 2; i++, j--) {
			if(s.charAt(i) == s.charAt(j)) {
				continue;
			}else {
				count++;
			}
		}
		if(count == 0) {
			System.out.println("Palindrome");
		}else {
			System.out.println("Not a palindrome");
		}
	}
}
