package pack.FullStack.Advanced.JavaEight;

import java.util.function.BiPredicate;
import java.util.function.Predicate;

//@SuppressWarnings("rawtypes")
public class FunctionalPredicateInterface {
	public static void main(String[] args) {
		Predicate<Integer> pre = a -> a > 10;
		System.out.println("Predicate: ");

		System.out.println(pre.test(11));
		System.out.println(pre.test(1));
		System.out.println(pre.test(-11 - 12));

		Predicate<String> pr = s -> s.equalsIgnoreCase("Java 8");
		System.out.println(pr.test("java 8"));
		
		
		System.out.println("Bi-Predicate: ");
		BiPredicate<String, Integer> bi = (a, b) -> a.length() == b;
		
		System.out.println(bi.test("Java", 8));
		System.out.println(bi.test("Hello", 5));
	}
}
