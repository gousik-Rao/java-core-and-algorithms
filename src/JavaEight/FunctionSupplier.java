package pack.FullStack.Advanced.JavaEight;

import java.util.function.Supplier;

public class FunctionSupplier {
	public static void main(String[] args) {
		Supplier<String> supply = () -> "Supplier Functional Interface";
		
		System.out.println(supply.get());
	}
}
