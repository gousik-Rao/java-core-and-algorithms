package pack.FullStack.BasicAdvance.OOPS;

public class Shape extends Inheritence{
	static {
		System.out.println("Static Shape Initializer");
	}
	public Shape(String b) {
		super(b);
		System.out.println(b);
		System.out.println("Shape constructor");
	}
	
//	Shape s = new Shape("Hello");

}
