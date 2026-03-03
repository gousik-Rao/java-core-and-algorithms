package pack.Collections.ArrayList;

import java.util.Arrays;

public class CustomArrayList {
	
	private int[] data;
	private static int DEFAULT_SIZE = 10;
	private int size = 0;
	
	public CustomArrayList() {
		this.data = new int[DEFAULT_SIZE];
	}
	
	public void add(int num) {
		if(isFull()) {
			resize();
		}
		data[size ++] = num;
	}
	
	@Override
	public String toString() {
		return "CustomArrayList [data=" + Arrays.toString(data) + ", size=" + size + "]";
	}

	private boolean isFull() {
		return size == data.length;
	}
	
	private void resize() {
//		If the size and the elements in the array list is equal to the total size. then wee create a new array and add old elements to the array
		int[] temp = new int[(int) (data.length * 1.5)];
//		Copying old elements to new array
		for(int i = 0; i < data.length; i++) {
			temp[i] = data[i];
		}
		data = temp;
	}
	
	public int size() { 
		return size; 
	}
	
	public int remove() {
		int removed = data[--size];
		return removed;
	}
	
	public int get(int index) {
		return data[index];
	}
	
	public void set(int index, int num) {
		data[index] = num;
	}
	
	public static void main(String[] args) {
		CustomArrayList list = new CustomArrayList();
		list.add(10);
		list.add(20);
		list.set(0, 34);
		
		System.out.println(list);
		
		for(int i = 1; i < 14; i++) {
			list.add(i * 2);
		}
		
		System.out.println(list);
	}
}
