package pack.FullStack.Advanced.JavaEight;

@FunctionalInterface
public interface Functional {
//	Since functional interface can have any number of static and default methods
	abstract void animal(int a);
	
	default void prey(){
		System.out.println("Im the Prey");
	}
	
	static void predator() {
		System.out.println("Static Predator");
	}
}
