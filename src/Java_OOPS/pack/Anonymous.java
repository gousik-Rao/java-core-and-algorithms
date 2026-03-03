package pack.FullStack.BasicAdvance.OOPS;


// Outer class
class Outer {

	String fr = " Who are you";
	
	public void print() {
		System.out.println("Outer class method");
	}
	
//	Inner class
	class OuterInner{
		void method() {
			System.out.println("Inner class method");
		}
	}
	
//	Static inner class
	static class StaticInner { 
		String name = "Who am I ?";
		
		public void printf() {
			System.out.println("Batman");
		}
	}
}


// Abstract Class
abstract class AbstractClass{
//	Abstract class constructor
	AbstractClass(){
	}
	
	abstract void one();
	abstract void two();
}


public class Anonymous{
	public static void main(String[] arg) {
//		Outer class object
		Outer o = new Outer();
		System.out.println(o.fr);
		o.print();
		
//		Inner class object creation using outer class
		Outer.OuterInner oi = o.new OuterInner(); // Creating object for inner class using outer class object reference
		System.out.println(o.fr);
		oi.method();
		
//		Static inner class object creation
		Outer.StaticInner si = new Outer.StaticInner(); // Creating object for static inner class using the outer class name, as the static elements are accessed using the class name
		System.out.println(si.name);
		si.printf();
		
//		 Anonymous class & methods
		AbstractClass ac = new AbstractClass() {

//			Implemented methods
			void one() {
				System.out.println("Abstract method one");
			}
			void two() {
				System.out.println("Abstract method two");
			}
		};
		ac.one();
		ac.two();

	}
}





















