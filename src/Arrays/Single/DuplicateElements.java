package pack.FullStack.BasicAdvance.Arrays.Single;

import java.util.Arrays;

public class DuplicateElements extends LeftRotate{

	public static void main(String[] arg) {
//		DuplicateElements dc = new PrintElements();
		
		// Initialization of array, which is declared in the JavaArrays class
		arr = new int[6];
		
		System.out.print("Enter values of the array: ");
		for(int i = 0; i < arr.length; i++) {
			arr[i] = s.nextInt();
		}
		

//		if(dc instanceof PrintElements pr) {
//			pr.printElements(); // Casting the DuplicateElements type reference variable to PrintElements reference svariable
//		}
		
//		dc.duplicateElements();

	}
	
	// This is used to override the printElements() method
//	void printElements() {
//	}

	public void duplicateElements() {
		System.out.print("Duplicate values in the array: ");
		for(int i=0; i < arr.length; i++) {
			int dup = arr[i];
			for(int j = i + 1; j < arr.length; j++) {
				if(arr[j] == dup) {
					System.out.print(arr[j] + " ");
				}
			}
		}
	}
}

class PrintElements extends DuplicateElements{
	public static void main(String[] args) {
		PrintElements pr = new PrintElements();
		
		// Initialization of array, which is declared in the JavaArrays class
		
		pr.printElements();
	}
	
	// Print elements
	public void printElements() {
		System.out.println(Arrays.toString(arr));
	}
}