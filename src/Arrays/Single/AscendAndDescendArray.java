package pack.FullStack.BasicAdvance.Arrays.Single;

import java.util.Arrays;

public class AscendAndDescendArray extends RightRotate{
	public static void main(String[] arg) {
//		AscendAndDescendArray aa = new AscendAndDescendArray();
		
		// Initialization of array, which is declared in the JavaArrays class
		arr = new int[6];
		
		System.out.print("Enter values of the array: ");
		for(int i = 0; i < arr.length; i++) {
			arr[i] = s.nextInt();
		}
		
		
//		aa.ascendingArray();
//		aa.descendingArray();
	}
	
	// Bubble Sort
	public void ascendingArray() {
		for(int j = 0; j < arr.length; j++) {
			for(int i=0; i < arr.length; i++) {
				if(i == arr.length - 1) {
					break;
				}
				if(arr[i] > arr[i + 1]) {
					int temp = arr[i];
					arr[i] = arr[i + 1];
					arr[i + 1] = temp;
				}
			}
		}
		
				/* OR */
		
//		Arrays.sort(arr);
		
		System.out.println("Array in ascending order: " + Arrays.toString(arr));
	}
	
	public void descendingArray() {
		for(int j = 0; j < arr.length; j++) {
			for(int i=0; i < arr.length; i++) {
				if(i == arr.length - 1) {
					break;
				}
				if(arr[i] < arr[i + 1]) {
					int temp = arr[i];
					arr[i] = arr[i + 1];
					arr[i + 1] = temp;
				}
			}
		}
		
				/* OR */
		
//		Arrays.sort(arr);
		
		System.out.println("Array in descending order: " + Arrays.toString(arr));
	}
}
