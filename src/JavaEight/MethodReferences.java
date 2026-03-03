package pack.FullStack.Advanced.JavaEight;

import java.util.function.Function;
import java.util.function.Predicate;

public class MethodReferences {
	
	MethodReferences(){
		System.out.println("Method Reference for Constructor");
	}
	
//	Instance method
	void display() {
		System.out.println("Method References in Java 8");	
	}
//	Static method
	static void sample() {
		System.out.println("Static Method References in Java 8");
	}
	
	public static void main(String[] args) {
//		Instance method reference
		MethodReferences mr = new MethodReferences();
		Fun f = mr :: display;
		f.example();
//		Static method reference using class name
		Fun fu = MethodReferences :: sample;
		fu.example();
//		Constructor reference using new keyword
		Fun fun = MethodReferences :: new;
		fun.example();
//		Referencing isEmpty() method in String to the test() method in Predicate.
		Predicate<String> p = String :: isEmpty;
		System.out.println(p.test("hello"));
		System.out.println(p.test(""));
//		Referencing toUpperCase() method in String to apply() method in Function.
		Function<String,String> fn = String :: toUpperCase;
		System.out.println(fn.apply("method reference"));
	}
}

@FunctionalInterface
interface Fun{
	abstract void example();
}