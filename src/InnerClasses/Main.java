package pack.FullStack.Advanced.InnerClasses;

public class Main {
	public static void main(String[] pqrs) {
		
		Greeting gt = new Greeting() { // Java creates a new method internally which will implement Greeting interface internally
			public void sayHello() {
				System.out.println("Hello King, I'm very sad because of your retirement :( ");
			}
		};
		gt.sayHello();
	}
}

interface Greeting{
	void sayHello();
}