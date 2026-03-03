package pack.Collections.Queues;

import java.util.LinkedList;
import java.util.Queue;

public class Queues {

	public static void main(String[] args) {
		Queue<Integer> que = new LinkedList<>();
		
		que.add(4);
		que.add(89);
		que.add(77);
		que.add(100);
		
		System.out.println(que.element()); // Retrieves the top element and throws exception if queue is empty          
		System.out.println(que.peek()); // Retrieves the top element and returns null if queue is empty
		System.out.println(que.poll()); // Removes the top element and returns null if the queue is empty
		System.out.println(que.remove()); // Removes the top element and throws exception if queue is empty
		
		System.out.println(que);
	}
}
