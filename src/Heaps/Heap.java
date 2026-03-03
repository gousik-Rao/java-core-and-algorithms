package pack.Heaps;

import java.util.ArrayList;
import java.util.List;

public class Heap<T extends Comparable<T>> {
	
	private List<T> list;
	
	public Heap() {
		list = new ArrayList<>();
	}
	
	private void swap(int first, int second) {
		T temp = list.get(first);
		list.set(first, list.get(second));
		list.set(second, temp);
	}
	
	private int parent(int index) {
		return (index - 1) / 2;
	}
	
	private int left(int index) {
		return (index * 2) + 1;
	}
	
	private int right(int index) {
		return (index * 2) + 2;
	}
	
	public void insert(T val) {
		list.add(val);
		upHeap(list.size() - 1);
	}

	private void upHeap(int i) {
		if(i == 0) {
			return;
		}
		int p = parent(i);
		if(list.get(i).compareTo(list.get(p)) < 0) {
			swap(i, p);
			upHeap(p);
		}
	}
	
	public T remove() throws Exception{
		if(list.isEmpty()) {
			throw new RuntimeException("Heap is empty");
		}
		
		T temp = list.get(0);
		
		T last = list.remove(list.size() - 1);
		if(!list.isEmpty()) 
			list.set(0, last); // Setting the last element as the root after deleting the root element              
		
		downHeap(0);
		
		return temp;
	}

	private void downHeap(int i) {
		int min = i;
		int left = left(i);
		int right = right(i);
		
		if(left < list.size() && list.get(min).compareTo(list.get(left)) > 0) {
			min = left;
		}if(right < list.size() && list.get(min).compareTo(list.get(right)) > 0) {
			min = right;
		}
		
		if(min != i) {
			swap(min, i);
			downHeap(min);
		}
	}
	
	
	public List <T> heapSort() throws Exception{
		List<T> data = new ArrayList<T>();
		
		while(! list.isEmpty()) {
			data.add(this.remove());
		}
		return data;
	}
	
	
	
	
	
	
}
