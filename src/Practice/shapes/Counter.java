package pack.Practice.shapes;

public class Counter {
	static int count;
	
	public Counter() {
		count++;
	}
	
	public static int getCount() {
		return count++;
	}
}
