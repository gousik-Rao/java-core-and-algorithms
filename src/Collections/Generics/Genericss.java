package pack.Collections.Generics;

public class Genericss {
	public static void main(String[] args) {
//		Printer<String, Integer> print = new Printer<>(20);
//		print.print();
//		
//		Printer<String, Integer> string = new Printer<>("Hello World");
//		string.print();
		
		Printer<Integer, String> third = new Printer<>(23, "New Java Version");
		third.print();
		third.operation();
		
		shout("Generics are Cool");
		shout(34);
		
		twoParameters("Java", 8);
	}
	
	private static <T> T shout(T thingToShout) {
		System.out.println(thingToShout);
		
		return thingToShout;
	}
	
	private static <T, V> void twoParameters(T thingToShout, V thingToBeSilent) {
		System.out.println(thingToShout + " " + thingToBeSilent);
	}
}
