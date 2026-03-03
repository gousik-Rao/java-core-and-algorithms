package pack.Collections.Stacks;

public class CustomStack {

	protected int[] data;
	private static final int DEFAULT_SIZE = 10;
	
	private int pointer = -1;
	
	public CustomStack(int size){
		this.data = new int[size];
	}
	
	public CustomStack() {
		this(DEFAULT_SIZE);
	}
	
	public boolean push(int item) {
		if(isFull()) {
			System.out.println("Stack is full!!");
			return false;
		}
		
		data[++pointer] = item;
		return true;
	}
	
	public int pop() throws StackEmptyException{
		if(isEmpty()) {
			throw new StackEmptyException("Cannot pop from an empty stack");
		}
		return data[pointer--];
	}
	
	public int peek() throws Exception{
		if(isEmpty()) {
			throw new StackEmptyException("Cannot peek from an empty stack");
		}
		return data[pointer];
	}
	
	protected boolean isFull() {
		return pointer == data.length - 1; // Pointer is at last index
	}
	
	private boolean isEmpty() {
		return pointer == -1; // Stack is empty
	}
}





















