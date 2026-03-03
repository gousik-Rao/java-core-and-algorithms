package pack.FullStack.BasicAdvance.JavaEight;

import java.util.StringJoiner;

public class StringJoinerss {
	public static void main(String[] args) {
		StringJoiner sj = new StringJoiner(", ", "[", "]"); // First is the delimiter, Second is is the prefix, Third is the suffix
		
		sj.add("Meta");
		sj.add("Amazon");
		sj.add("Apple");
		sj.add("Netflix");
		sj.add("Google");
		sj.add("Microsoft");
		sj.add("Nvidia");
		
		System.out.println(sj);
		
		StringJoiner sjr = new StringJoiner(", ", "[", "]");
		sjr.add("Accenture");
		sjr.add("Zoho");
		sjr.add("TCS");
		sjr.add("Infosys");
		sjr.add("Cognizant");
		sjr.add("Oracle");
		
		System.out.println(sjr);
		
		System.out.println(sjr.merge(sj)); // To join 2 StringJoint objects we use merge()
		
	}
}
