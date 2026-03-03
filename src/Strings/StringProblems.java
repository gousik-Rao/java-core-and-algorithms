package pack.FullStack.Advanced.Strings;

public class StringProblems {
	
	public static void main(String[] args) {
		StringProblems sp = new StringProblems();
		
		sp.one("Welcome To Java");
	}
	
	public void one(String str) {
//		1. input    : welcome to java
//	    output  : wELCOME tO jAVA
		
		StringBuilder sb = new StringBuilder(str);
		
		for(char ch : str.toCharArray()) {
			if(Character.isUpperCase(ch)) {
				Character.toLowerCase(ch);
			}else if(Character.isLowerCase(ch)) {
				Character.toUpperCase(ch);
			}else {
				sb.append(ch);
			}
		}
		System.out.println(sb.toString());
	}
}

/* 

2.  input    : welcome to java
    output  : Welcome To Java

3.Write a program to remove all consonents from the string "Hello, have a good day".

4.Input a string of alphabets. Find out the number of occurrence of all alphabets in that string. 

5.write a program to swapping two strings.

6.Write a program to find the number of vowels, consonents, digits, special characters and white space characters in a string.

7. How do you convert string to integer and integer to string in Java?

8.  input   : welcome to java
    output  : emoclew ot avaj

9. Write a Java program to reverse a given string with preserving the position of spaces?

For example, if “I Am Not String” is the given string then the reverse of this string with preserving the position of spaces is “g ni rtS toNmAI”.

10. Write a Java program to check whether two strings are anagram or not?
*/