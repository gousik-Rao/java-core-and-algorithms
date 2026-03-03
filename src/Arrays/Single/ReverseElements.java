package pack.FullStack.BasicAdvance.Arrays.Single;

import java.util.Arrays;

public class ReverseElements extends PrintElements {
	
	public static void main(String[] args){
		
//		ReverseElements re = new ReverseElements();
		
		// Initialization of array, which is declared in the JavaArrays class
		arr = new int[6];
		
		System.out.print("Enter values of the array: ");
		for(int i = 0; i < arr.length; i++) {
			arr[i] = s.nextInt();
		}
		
//		re.reverseElements();
		System.out.println(Arrays.toString(arr));
		
		s.close();
	}
	
	// Reverse elements in a array
	public void reverseElements() {
		for(int i=0; i <= arr.length / 2; i++) {
			int temp = arr[i];
//			System.out.println(arr[arr.length - i -1]);
			arr[i] = arr[arr.length -1 - i];
			arr[arr.length - 1 - i] = temp;
		}
	}
}
