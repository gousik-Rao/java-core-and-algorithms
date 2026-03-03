package pack.FullStack.Advanced.InnerClasses;

public class OuterClass {
//	Static inner class
	static class Nested {
		static void printMessage(String message) {
			System.out.println(message);
		}
	}
	public static void main(String[] pqrs) {
		Nested.printMessage("Hello World");
	}
}
