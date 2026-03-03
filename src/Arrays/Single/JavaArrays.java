package pack.FullStack.BasicAdvance.Arrays.Single;

import java.util.Arrays;
import java.util.Scanner;

@SuppressWarnings("preview")
public class JavaArrays {
	public static Scanner s = new Scanner(System.in);
	static int[] arr;
;

	// Main method
	public static void main(String[] arg) {
		JavaArrays j = new JavaArrays();
		
//		j.singleArray();
//		j.multiArray();
		j.jaggedArray();
		
	}
	
//	2D array
	public void multiArray() {
		// Arrays in java
		int[][] arr = new int[3][3];
		System.out.println("Enter elements of the array: ");
		for(int i = 0; i < arr.length; i++) {
			for(int j = 0; j < arr[i].length; j++) {
				arr[i][j] = s.nextInt();
			}
		}
		
		for(int val[] : arr) {
			System.out.println(Arrays.toString(val));
		}
	}
	
	// Jagged Array // One example is mobile models in various brands
	public void jaggedArray() {
		System.out.print("Enter no.of rows: ");
		int[][] arr = new int[s.nextInt()][];
		int num = 1;
		
		// Enter colum values for each row
		
		// Enter array values
		for(int i = 0; i < arr.length; i++, num++) {
			System.out.print(STR."Enter column size in row \{num}: ");
			arr[i] = new int[s.nextInt()]; 
			System.out.print("Enter values: ");
			for(int j = 0; j < arr[i].length; j++) {
				arr[i][j] = s.nextInt();
			}
		}
		
		// Print the 2D array using the for-each loop
		for(int val[] : arr) {
			System.out.println(Arrays.toString(val));
		}
	}
	
	// Single array
	public void singleArray() {
		// Arrays in java

		int[] arr = new int[5];
//		int[] brr = {1,2,3,4,5,6,7,8,9};
		System.out.println("Enter elements of the array: ");

		// To enter values into the array
		for(int i = 0; i < arr.length; i++) {
			arr[i] = s.nextInt();
		}
				
		// To display values of the array using for-each loop
		for(int a : arr) {
			System.out.print(a + " ");
		}
		
		// Display using toString() method
//		System.out.println(Arrays.toString(arr));
	}
	
	
}
