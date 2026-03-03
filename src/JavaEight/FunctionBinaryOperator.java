package pack.FullStack.Advanced.JavaEight;

import java.util.function.BinaryOperator;
import java.util.function.UnaryOperator;

public class FunctionBinaryOperator {
	public static void main(String[] args) {
		BinaryOperator<Integer> bi = (a, b) -> a + b;
		
		System.out.println(bi.apply(10, 190));
		
		UnaryOperator<String> un = a -> a;
		System.out.println(un.apply("Java Software Development"));
	}
}
