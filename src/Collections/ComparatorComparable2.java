package pack.FullStack.Advanced.Collections;

import java.util.ArrayList;
import java.util.Collections;

@SuppressWarnings({ "unchecked", "rawtypes" })
public class ComparatorComparable2 implements Comparable{
	Integer rollNo, mark;
	String name;
	ComparatorComparable2(Integer rollNo, String name, Integer mark){
		this.rollNo = rollNo;
		this.name = name;
		this.mark = mark;
	}
	
	public static void main(String[] args) {
		ArrayList<ComparatorComparable2> arr = new ArrayList<>();
		
		arr.add(new ComparatorComparable2(101, "Ajith", 89));
		arr.add(new ComparatorComparable2(102, "Vijay", 67));
		arr.add(new ComparatorComparable2(103, "Malavika", 88));
		arr.add(new ComparatorComparable2(104, "Dhanush", 77));
		Collections.sort(arr); // This internally calls the compareTo() method, so we don't need to explicitly mention.
		System.out.println(arr);
	}
	@Override
	public int compareTo(Object t) {
		ComparatorComparable2 o = (ComparatorComparable2) t;

		int result = name.compareTo(o.name);
		if(result > 1) { return +1; }
		else if(result < 1) { return -1 ; }
		else { return 0; }
//		Other way -->
//		return name.compareTo(o.name);
	}
	
	
	@Override
	public String toString() {
		return "Roll No: " + rollNo + " Name: " + name + " Mark: " + "\n";
	}
}
