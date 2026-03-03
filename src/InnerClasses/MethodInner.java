package pack.FullStack.Advanced.InnerClasses;

//import java.util.Arrays;

public class MethodInner {
	int s = 10;
	public static void main(String[] pqrs) {
//		System.out.println(Arrays.toString(pqrs));
		MethodInner mi = new MethodInner();
		
		mi.demo();
	}
	
	void demo() {
		int a = 20;
		System.out.println(s);
//		Class inside another method. Used for temporary purposes
		class Inner {
			void method() {
				System.out.println("Method inside");
				System.out.println(s);
				System.out.println(a);
			}
		}
		Inner in = new Inner();
		in.method();
	}
}
