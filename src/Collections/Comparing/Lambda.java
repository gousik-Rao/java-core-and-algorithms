package pack.Collections.Comparing;

import java.util.ArrayList;
import java.util.function.Consumer;

public class Lambda {
	@SuppressWarnings("unused")
	public static void main(String[] args) {
		ArrayList<Integer> arr = new ArrayList<>();
		for(int i = 1; i <= 5; i++) {
			arr.add(i * 2 / 3 + 3);
		}
		
		Consumer<Integer> con = item -> System.out.print(item * 2 + "'s ");
		arr.forEach(con);
//		System.out.println();
//		arr.forEach(item -> System.out.print(item + " "));
		con.accept(90);
		
		Operation sum = (a, b) -> a + b;
		Operation prod = (a, b) -> a * b;
		Operation sub = (a, b) -> a - b;
		
		Lambda l = new Lambda();
		System.out.println("\n" + l.operate(4, 06, prod));
	}
	
	private int operate(int a, int b, Operation op) {
		return op.operation(a, b);
	}
}

@FunctionalInterface
interface Operation {
	int operation(int a, int b);
}