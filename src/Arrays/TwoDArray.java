package pack.Arrays;

import java.util.Arrays;
import java.util.Scanner;

public class TwoDArray {
	@SuppressWarnings("unused")
	public static void main(String[] arg) {
		Scanner s = new Scanner(System.in);
		
		int[][] arr = new int[3][3];
		
		int[][] arr1 = {
				{1, 2, 3}, // 0th index
				{3, 4}, // 1st index
				{4, 5, 6, 9} // 2nd index
		};
		
		// input values in a 2D array
//		System.out.println("Enter values");
//		for(int i=0; i < arr.length; i++) {
//			for(int j=0; j < arr[i].length; j++) {
//				arr[i][j] = s.nextInt();k
//			}
//			System.out.println();
//		}
		
		// print using Arrays.toString() method
//		for(int i=0; i < arr.length; i++) {
//			System.out.println(Arrays.toString(arr[i]));
//		}
		
		// print using enhanced for loop
//		for(int[] num : arr) {
//			System.out.println(Arrays.toString(num));
//		}
		
		// using String arrays
		String[][] str = new String[3][3];
		
//		System.out.println("Enter Strings : ");
//		for(int i=0; i < str.length; i++) {
//			for(int j=0; j < str[i].length; j++) {
//				str[i][j] = s.next();
//			}
//		}
		
		for(int[] st : arr1) {
			System.out.println(Arrays.toString(st));
		}
		
		s.close();
	}
}
