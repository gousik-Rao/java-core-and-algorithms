package pack.FullStack.BasicAdvance.Collections.Hashs;

import java.util.Date;

@SuppressWarnings("deprecation")
public class Comparables implements Comparable<Comparables>{
	
	String name;
	int age;
	
	Date d = new Date(2003, 07, 16);
	private java.util.Date sh = new java.util.Date();
	
	Comparables(int age, String name){
		this.name = name;
		this.age = age;
	}
	public int compareTo(Comparables i) {
		return this.age - i.age;
	}
	public static void main(String[] pqrs) {
		Comparables cs = new Comparables(25,"Jenish");
		Comparables css = new Comparables(27,"Rohan");

		System.out.println(css.compareTo(cs));
		
		System.out.println(cs.sh.before(cs.d));
	}
}
