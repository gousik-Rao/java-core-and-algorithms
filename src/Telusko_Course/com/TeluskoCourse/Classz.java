package com.TeluskoCourse;

import java.util.Arrays;
import java.util.Scanner;

class Loader extends Classz{
	static {
		System.out.println("Static Block Initialization using Class class :)");
	}
	
	void load() {
		System.out.println("Loader class");
	}
}

public class Classz {
	
	Scanner s = new Scanner(System.in);
	
	
	public static void main(String[] args) throws ClassNotFoundException {
		Classz cl = new Loader();
//		Loader load;

		if(cl instanceof Loader load) {
			load = (Loader)cl;
			load.load();
		}else {
			System.out.println("Class can't be downcasted!!");
		}
		
//		Classz cl = load;
		
//		cl.toString();
		
		Class.forName("com.TeluskoCourse.Classz");
		
//		cl.MultiArray();
//		cl.jaggedArray();
//		Arrays.fill(pass, '\0'); -> Replaces the aharacters in the char array with 0
		
	}
	
//	Jagged array
	void jaggedArray() {
		System.out.println("Jagged Array");
		System.out.print("Enter no of rows in the array: ");
		int rows = s.nextInt();
		
		int dummy = 1;
		
		int[][] dArray = new int[rows][];

		for(int idx = 0; idx < rows; idx++) {
			System.out.print("Enter no of columns in the " + dummy + (dummy == 1 ? "st" : dummy == 2 ? "nd" : dummy == 3 ? "rd" : "th") + " row: ");
			
			int columns = s.nextInt();
			dArray[idx] = new int[columns]; 
			
			System.out.print("Enter element(s) of " + dummy + (dummy == 1 ? "st" : dummy == 2 ? "nd" : dummy == 3 ? "rd" : "th") + " row: ");
			dummy++;
			for(int jdx = 0; jdx < columns; jdx++) {
				int colValues = s.nextInt();
				dArray[idx][jdx] = colValues;
			}
		}
		
		System.out.println("\nJagged Array");
		for(int[] one : dArray) {
			for(int two : one) {
				System.out.print(two + " ");
			}
			System.out.println();
		}
//		System.out.println(Arrays.deepToString(dArray));
	}
	
//	Multi dimensional array
	void MultiArray() {
		int[][][] D = new int [2][2][2];
		
		System.out.println(Arrays.deepToString(D));
		
		for(int idx = 0; idx < D.length; idx++) {
			for(int jdx = 0; jdx < D.length; jdx++) {
				for(int kdx = 0; kdx < D.length; kdx++) {
					D[idx][jdx][kdx] = (int) (Math.random() * 100);
				}
			}
		}
		
		for(int one[][] : D) {
			for(int two[] : one) {
				for(int three : two) {
					System.out.print(three + " ");
				}
				System.out.println();
			}
			System.out.println();
		}
	}
}
