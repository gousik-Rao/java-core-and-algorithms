package pack.FullStack.BasicAdvance.Arrays.Single;

import java.util.Arrays;

public class CopyArray extends JavaArrays{
	
	// Main Method
	public static void main(String[] arg) {
//		CopyArray ap = new CopyArray();
		
//		ap.copyArray();
		
	}
	
	// Copy elemnts from one array to another
	public void copyArray() {
		System.out.print("Enter no.of elements: ");
		int[] arr1 = new int[s.nextInt()];
		
		System.out.print("Enter array values: ");
		for(int i = 0; i < arr1.length; i++) {
			arr1[i] = s.nextInt();
		}
		
		System.out.println("Array 1: " + Arrays.toString(arr1));
		int[] arr2 = new  int[arr1.length];
		
		// Copy each element in array 1 to array 2
		for(int i = 0; i < arr2.length; i++) {
			arr2[i] = arr1[i];
		}
					/* OR */
		
//		int[] arr2 = Arrays.copyOf(arr1, arr1.length);
		// print array 2
		System.out.println("Array 2: " + Arrays.toString(arr2));
		
		// modify index 1 and print array 1
		arr1[1] = 0;
		System.out.println("Modified Array 1: " + Arrays.toString(arr1));
		
		// modify index 2 and print array 2
		arr2[2] = 10;
		System.out.println("Modified Array 2: " + Arrays.toString(arr2));
	}
	
}
