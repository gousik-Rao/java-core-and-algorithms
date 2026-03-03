package pack.Polymorphism;

public class Main {
	
	@SuppressWarnings("unused")
	public static void main(String[] arg) {
		
	Shape shape = new Shape();
	Circle circle = new Circle();
	
	// Dynamic method dispatching
	Shape square = new Square();
	
	square.area();
	}
}
