package pack.Collections.Generics;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class WildCardGeneric {
	public static void main(String[] args) {
		List<Serializable> intList = new ArrayList<>();
		intList.add(30);
//		printList(intList); // Since Integer is not a sub class of String we get an error
		
		List<String> string = new ArrayList<>();
		string.add("Hello World");
		printList(string);
	}
	
	private static void printList(List<? extends Serializable> print) {// ? - Wild card we can also set as bounded
		System.out.println(print);
	}
}
