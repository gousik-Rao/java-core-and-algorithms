package pack.FullStack.Advanced.JavaEight;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class LambdaExpression { // Marker interface - RandomAccess
	public static void main(String[] args) {
		Functional fun = a -> System.out.println("I'm the predator");
		fun.animal(10); // Abstract method calling
		fun.prey(); // Default method calling
		Functional.predator(); // Static method calling
		
		LambdaExpression le = new LambdaExpression();
		le.memo();
	}
	Functional fun1 = a ->  System.out.println("I'm the predator");
	Runnable run = () -> { System.out.println("Overriden Run Method"); System.out.println(Thread.currentThread().getName()); };
//	New thread created using Lambda Expressions
	void memo() {
		fun1.animal(10);
		Thread th = new Thread(run);
		th.start();
		
		ArrayList<Integer> in = new ArrayList<>();
		in.add(20);
		in.add(10);
		in.add(100);
		in.add(-30);
		Collections.sort(in, compare);
		System.out.println(in);
		Collections.sort(in, compare1);
		System.out.println(in);
	}
//	Here override Compare() method.
	Comparator<Integer> compare = (x, y) -> x-y; // x-y means exactly that: x > y return +1, x < y return -1, x == y return 0. y-x is the opposite (Descending order)
	Comparator<Integer> compare1 = (x, y) -> y-x; // Descending order
}

/*


















*/