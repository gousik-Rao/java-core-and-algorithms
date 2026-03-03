package pack.FullStack.Advanced.Strings;

import java.util.ArrayList;
import java.util.List;

public class Task3 {
	public static void main(String[] pqrs) {
		Task3 t3 = new Task3();
		
//		t3.method1("good morning");
//		t3.method2("Hi how are you");
		t3.method3("Muttum");
		t3.method4("Hi Hello vanakam da makkalae J Boyzz");
	}
	
	void method1(String str) {
		for(int i = str.length() - 1; i >= 0; i --) {
//			System.out.println(i);
			System.out.print(str.charAt(i));
		}
		System.out.println();
	}
	
	void method2(String str) {
		char[] temp = new char[str.length()];
		String st = "";
		for(int i = str.length() - 1, j = 0; i >= 0; i --, j++) {
//			System.out.println(i);
			temp[j] = str.charAt(i);
			st += temp[j];
		}
		String[] ch = str.split(" ");
		for(int i = 0; i < ch.length; i++) {
			System.out.println(ch[i]);
		}
		System.out.println();
		String[] plot = st.split(" " );
		for(int i = 0; i < plot.length; i++) {
			System.out.println(plot[i]);
		}
	}
	
	void method3(String str) {
		String temp = str.toLowerCase();
		int l = 0;
		for(int i = 0; i < temp.length(); i++) {
			if(temp.charAt(i) != temp.charAt(temp.length() - 1 - i)) {
				System.out.println(str + " is not a Palindrome!");
				l++;
				break;
			}	
		}
		System.out.println(l != 0 ? "" : str + " is a Palindrome");
	}
	
	void method4(String str) {
		System.out.println(str);
		char[] ch = str.toCharArray();
		List<Character> charch = new ArrayList<Character>();
		for(int i = 0; i < str.length(); i++) {
			int count = 0;
			for(int j = 0; j < str.length(); j++) {
				if(ch[i] == ch[j]) {
					count++;
				}
			}
			if(count % 2 != 0 && !(charch.contains(ch[i]))) {
				System.out.println(ch[i] + " - " + count);
				charch.add(ch[i]);
			}
		}
	}
}






