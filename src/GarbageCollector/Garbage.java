package pack.FullStack.Advanced.GarbageCollector;

public class Garbage {
	int a = 10;
	String s = "Good evening";
	public static void main(String[] pqrs) {
		Garbage g = new Garbage();
		System.out.println(g.a);
//		System.out.println(g.s);
		
//		Nulling an object
//		g = null;
		
//		Reassigning an object
//		Garbage t = new Garbage();
//		Garbage t1 = new Garbage();
//		t = t1;
//		System.out.println(t.s);
//		System.out.println(t1.s);
		
//		Creating Anonymous object (Name less objects)
//		System.out.println(new Garbage().a);
		method();

//		Calling Garbage Collector in our program
		System.gc();
	}
	
//	Creating methods inside a method
	static void method() {
		Garbage gh = new Garbage();
		System.out.println(gh.a);
	}
	
	@Override
	protected void finalize() {
		System.out.println("Garbage Collector Invoked");
	}
}
