package pack.Collections.ArrayList;

import java.util.Arrays;

@SuppressWarnings("unchecked")
// Here T should be either Number class or sub classes of Number class
public class WildCardEx<T extends Number> {
	
	private Object[] data;
	private static int DEFAULT_SIZE = 10;
	private int size = 0;
	
	public WildCardEx() {
		this.data = new Object[DEFAULT_SIZE];
	}
	
//	This is Wild card example
	public void getList(WildCardEx<? super Number> list) {
		
		for(Object ob : data) {
			System.out.println(ob);
		}
	}
	public void add(T num) {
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
		Object[] temp = new Object[(int) ((data.length * 3) / 2)];
//		Copying old elements to new array
		for(int i = 0; i < data.length; i++) {
			temp[i] = data[i];
		}
		data = temp;
	}
	
	public int size() {
		return size; 
	}
	
	public T remove() {
//		T removed = (T)data[--size];
		return (T)data[--size];
	}
	
	public T get(int index) {
		return (T)data[index];
	}
	
	public void set(int index, int num) {
		data[index] = num;
	}
	
	public static void main(String[] args) {
//		WildCardEx<Boolean> list = new WildCardEx<>(); -> is not possible

		WildCardEx<Integer> list = new WildCardEx<>();
		list.add(10);
		list.add(20);
		list.add(34);
		
		System.out.println(list);
		
		for(int i = 1; i < 9; i++) {
			list.add(i * 2);
		}
		
	}
}
