package pack.FullStack.BasicAdvance.Arrays.Single;

import java.util.Arrays;

public class LargestInArray extends AscendAndDescendArray{
	public static void main(String[] args) {
//		LargestInArray ta = new LargestInArray();
		
		// Initialization of array, which is declared in the JavaArrays class
		arr = new int[6];
		
		System.out.print("Enter values of the array: ");
		for(int i = 0; i < arr.length; i++) {
			arr[i] = s.nextInt();
		}
				
		
//		ta.largestInArray();
	}
	
	static void hello() {
		System.out.println("Large");
	}
	
	public void largestInArray() {
		System.out.print("Which nth largest number you need from the array: ");
		int x = s.nextInt();
		for(int j=0; j < arr.length; j++) {
			for(int i = 0; i < arr.length; i++) {
				if(i == arr.length - 1) {
					break;
				}
				if(arr[i] > arr[i + 1]) {
					int temp  = arr[i + 1];
					arr[i + 1] = arr[i];
					arr[i] = temp;
				}
			}
		}
		System.out.println(Arrays.toString(arr));
		System.out.print(x + " Largest: " + arr[arr.length - x]);

	}
}
