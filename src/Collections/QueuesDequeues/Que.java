package pack.FullStack.BasicAdvance.Collections.QueuesDequeues;

import java.util.Deque;
import java.util.LinkedList;
import java.util.Queue;

public class Que {
	public static void main(String[] pqrs) {
//		In queue we can only remove element from the head and add elements to the tail
		Queue<String> qu = new LinkedList<>(); // (First-IN, First-OUT) 
		qu.add("Hello");
		qu.add("World");
		qu.add("Java");
		qu.add("Program");
		System.out.println(qu);
		
		qu.remove(); // Removes the specified object if it contains in the queue
//		These methods can't be used for a single ended queue as it only supports FIFO.
//		qu.removeFirst();
//		qu.removeLast();
//		qu.removeLastOccurrence("Hello");
		
		System.out.println(qu);
		
//		In double ended queue, we can add and remove objects from both the ends. It doesn't follows FIFO or LILO orders !!!! 
		Deque<String> dequ = new LinkedList<>();
		dequ.add("Vanakam");
		dequ.add("Namaste");
		dequ.add("Hello");
		dequ.add("Aliya");
		
		System.out.println(dequ);
		dequ.remove();
		dequ.removeFirst();
		dequ.removeLast();
		dequ.removeLastOccurrence("Hello");
		System.out.println(dequ);
	}
}
