package pack.Collections.Queues;

public class CustomQue {

	private int[] data;
	private static final int DEFAULT_SIZE = 10;
	
	int end = 0;
	
	public CustomQue() {
		this(DEFAULT_SIZE);
	}
	
	public CustomQue(int size) {
		this.data = new int[size];
	}
	
	
	public boolean insert(int item) {
		if(isFull()) {
			return false;
		}
		data[end++] = item;
		return true;
	}
	
	public int remove() throws Exception{
		if(isEmpty()) {
			throw new Exception("Queue is empty");
		}
		int removed = data[0]; // Removed item
		
//		Shift items to the left
		for(int idx = 1; idx < end; idx++) {
			data[idx - 1] = data[idx];
		}
		end--;
		return removed;
	}
	
	public int getFront() throws Exception{
		if(isEmpty()) {
			throw new Exception("Queue is empty");
		}
		return data[0];
	}
	
	public void display() {
		for(int idx = 0; idx < end; idx ++) {
			System.out.print(data[idx] + " <- ");
		}
		System.out.println("END");
	}
	
	protected boolean isFull() {
		return end == data.length; // Pointer is at last index
	}
	
	private boolean isEmpty() {
		return end == 0; // Stack is empty
	}
}























