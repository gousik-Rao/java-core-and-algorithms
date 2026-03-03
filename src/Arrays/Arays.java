package pack.Arrays;

import java.util.Arrays;
import java.util.Scanner;

public class Arays {
	public static void main(String[] arg) {
		Scanner s = new Scanner(System.in);
		Arays ar = new Arays();
		
		System.out.println("Enter numbers to store in array : ");
		int[] arr = new int[5];
		
		// enter input using normal for loop
		for(int i=0; i < arr.length; i++) {
			arr[i] = s.nextInt();
		}
		
		// Print array value using enhanced for loop
		for(int x : arr) {
			System.out.print(x + " ");
		}
		
		// Using an Array class to print the array created
		System.out.println(Arrays.toString(arr));
		arr[3] = 100;
		ar.changeArray(arr);
		System.out.println(Arrays.toString(arr));
		System.out.println(Arrays.toString(arr));
		
		s.close();
	}
	public void changeArray(int[] num) {
		
		num[2] = 9;
	}
}
