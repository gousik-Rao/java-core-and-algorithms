package pack.FullStack.Advanced.JavaEight;

import java.util.function.BiFunction;
import java.util.function.Function;

public class FunctionBiFunction {
	public static void main(String[] args) {
		Function<Integer, String> fun = (a) -> "Java " + a; // Here we define the return type as String
		
		System.out.println(fun.apply(8));
		
		
		BiFunction<String, String, String> bi = (a, b) -> a.concat(" " + b);
		
		System.out.println(bi.apply("Java", "Full Stack"));
	}
}
