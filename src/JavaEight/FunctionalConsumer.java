package pack.FullStack.Advanced.JavaEight;

import java.util.function.BiConsumer;
import java.util.function.Consumer;

public class FunctionalConsumer {
	public static void main(String[] args) {
		Consumer<Integer> con = (a) -> System.out.println(a + " is the parameter passed");
		con.accept(10);
		
		BiConsumer<Integer, String> bi = (a, s) -> System.out.println(s + a + " BiConsumer Interface");
		bi.accept(8, "Java ");
	}
}
