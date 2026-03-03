package pack.Collections.Queues;

public class DynamicQueue extends CircularQueue{

	public DynamicQueue() {
		super();
	}
	
	public DynamicQueue(int size) {
		super(size);
	}
	
	@Override
	public boolean insert(int item) {
		if(isFull()) {
			int[] temp = new int[data.length * 2];
			
			for(int idx = 0; idx < data.length; idx++) {
				temp[idx] = data[(front + idx) % data.length]; // Copy from old array to new one
			}
			front = 0;
			end = data.length;
			data = temp;
		}
		
		return super.insert(item);
	}
}
