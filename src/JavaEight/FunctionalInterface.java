package pack.FullStack.BasicAdvance.JavaEight;

public class FunctionalInterface {
	public static void main(String[] args) {
		
//		Using Lambda Expressions, for a Single Abstract Method Interface
		Inter inr = () -> {
			System.out.println("Method 1 calling using Lambda Expression");
		};
		inr.method1();
		
//		This is not possible as the Interf interface has 2 abstract methods
//		Interf nr = ()->{
//			
//		};
		Interf inrf = new Interf() {
			@Override
			public void method2() {
				System.out.println("Method 2 not using Lambda Expression");
			}
		};
		inrf.method3(); // We can call the default methods in a interface using the anonymous class object reference.
		Interf.method4(); // We can call static methods in the interface using the interface name.
		
//		Definition of abstract method in interface without using Lambda expressions
		Inter in = new Inter() {
			@Override
			public void method1(){
				System.out.println("Method 1 calling without using Lambda Expression");
			}
		};
		in.method1();
	}
}

// Functional Interface, because it has only one abstract method !!
// If more than one abstract method is declared in the interface then we can't use Lambda expressions
interface Inter {
	abstract void method1();
//	abstract void method2(); Gives error as Functional Interfaces should have only one abstract method, 
						  // so we can use Lambda Expressions for that using Anonymous classes. 
}

// Not a functional interface, as it has 2 abstract methods
interface Interf {
	abstract void method2();
	default void method3() {
		System.out.println("Default Method 3");
	}
	static void method4() {
		System.out.println("Static Method 4");
	}
}