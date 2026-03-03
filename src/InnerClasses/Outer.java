package pack.FullStack.Advanced.InnerClasses;


public class Outer {
	private int a = 20;
//	Inner class, which is used to access a private variable in another class
	class Sample {
		int b = 30;
		void method() {
			System.out.println(a + " " + b);
		}
	}
	public static void main(String[] arg) {
		Outer obj = new Outer();
		obj.demo();
		System.out.println(obj.a);
//		Creating inner class object using outer class object reference
		Sample sam = obj.new Sample();
		sam.method();
	}
	
	void demo() {
		System.out.println(a);
	}
}
