package pack.Collections.Stacks;

public class DynamicStack extends CustomStack{

	public DynamicStack() {
		super();
	}
	
	public DynamicStack(int size) {
		super(size);
	}
	
	@Override
	public boolean push(int item) {
//		This takes care of it being full
		if(this.isFull()) {
			int[] temp = new int[data.length * 2];
			
			for(int idx = 0; idx < data.length; idx++) {
				temp[idx] = data[idx];
			}
			data = temp;
		}
//		insert item
		return super.push(item);
	}
}
