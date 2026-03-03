package pack.Arrays;

import java.util.Arrays;
import java.util.Scanner;

public class NoColumnFix {
	public static void main(String[] arg) {
		
		Scanner s = new Scanner(System.in);
		int[][] arr = {
				{1 ,2 ,3},
				{4, 5},
				{7, 8, 9, 11}
		};
		
		// printing before modifying
		for(int[] a : arr) {
			System.out.println(Arrays.toString(a));
		}
		
		// modifying
		for(int i=0; i < arr.length; i++) {
			for(int j=0; j < arr[i].length; j++) {
				arr[i][j]= s.nextInt();
			}
		}
		
		// printing after modifying
		for(int[] a : arr) {
			System.out.println(Arrays.toString(a));
		}
		
		s.close();
	}
}
