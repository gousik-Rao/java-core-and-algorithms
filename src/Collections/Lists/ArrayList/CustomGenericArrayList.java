package pack.Collections.ArrayList;

import java.util.Arrays;

@SuppressWarnings("unchecked")
public class CustomGenericArrayList<T> {
	
	private Object[] data;
	private static int DEFAULT_SIZE = 10;
	private int size = 0;
	
	public CustomGenericArrayList() {
		this.data = new Object[DEFAULT_SIZE];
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
		Object[] temp = new Object[(int) (data.length * 1.5)];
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
		return (T) data[--size];
	}
	
	public T get(int index) {
		return (T)data[index];
	}
	
	public void set(int index, T value) {
		data[index] = value;
	}
	
	public static void main(String[] args) {
//		CustomArrayList list = new CustomArrayList();
//		list.add(10);
//		list.add(20);
//		list.add(34);
//		
//		System.out.println(list);
//		
//		for(int i = 1; i < 14; i++) {
//			list.add(i * 2);
//		}
//		System.out.println(list);
		
		CustomGenericArrayList<Object> one = new CustomGenericArrayList<>();
		
		one.add("String");
		one.add(3);
		
		System.out.println(one);
	}
}
