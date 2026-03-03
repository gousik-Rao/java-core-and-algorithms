package pack.Collections.Queues;

import java.util.ArrayDeque;
import java.util.Deque;

public class Deques {

	public static void main(String[] args) {
		Deque<Integer> deq = new ArrayDeque<>();
		
		deq.add(40);
		deq.add(30);
		deq.add(56);
		
		deq.push(100); // This inserts the element in the first place.
		
		System.out.println(deq);
		
		deq.removeLast();
		System.out.println(deq);
	}
}










