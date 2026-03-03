package pack.FullStack.BasicAdvance.Arrays.Single;

import java.util.Arrays;

@SuppressWarnings("unused")
public class EvenElements extends ReverseElements{
	public static void main(String[] arg) {
//		EvenElements ev = new EvenElements();
		
		// Initialization of array, which is declared in the JavaArrays class
		arr = new int[6];
		
		System.out.print("Enter values of the array: ");
		for(int i = 0; i < arr.length; i++) {
			arr[i] = s.nextInt();
		}
		
		// Sorting the array
//		Arrays.sort(arr);
		
		// Printing even elements
//		int prev = Integer.MIN_VALUE;
//		System.out.print("Even Element(s) in the array: ");
//		for(int a : arr) {
//			if(a != prev) {
//				ev.evenElements(a);
//			}
//			prev = a;
//		}
		System.out.println();
		
		// Printing elements in even position in the array
		System.out.print("Elements in the Odd position: ");
//		ev.oddElements();
		System.out.println();
		// Printing elements in the odd position in the array
		System.out.print("Elements in the Even position: ");
//		ev.evenElements();
	}
	
	
	// Printing elements in the odd position in the array
	public void oddElements() {
		for(int i=0; i < arr.length; i += 2) {
			System.out.print(arr[i] + " ");
		}
	}
	
	// Printing elements in the even position in the array
	public void evenElements() {
		for(int i=1; i < arr.length; i += 2) {
			System.out.print(arr[i] + " ");
		}
	}
	
	// Printing even elements in the array
	public void evenElements(int x) {
		if(x % 2 == 0) {
			System.out.print(x + " ");
		}
		
	}
}
