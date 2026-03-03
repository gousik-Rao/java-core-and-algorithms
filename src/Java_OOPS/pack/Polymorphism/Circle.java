package pack.Polymorphism;

public class Circle extends Shape{
	
	// This will run when object of circle is created
	// Hence it is overriding the parent method
	@Override
	void area() {
		System.out.println("Area is 3.14 * r ^ 2");
	}
}
