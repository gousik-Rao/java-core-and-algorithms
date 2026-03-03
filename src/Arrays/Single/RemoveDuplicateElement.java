package pack.FullStack.BasicAdvance.Arrays.Single;

import java.util.Arrays;

public class RemoveDuplicateElement extends LargestInArray{
	public static void main(String[] arg) {
		RemoveDuplicateElement rd = new RemoveDuplicateElement();
		
		// Initialization of array, which is declared in the JavaArrays class
		arr = new int[6];
		
		System.out.print("Enter values of the array: ");
		for(int i = 0; i < arr.length; i++) {
			arr[i] = s.nextInt();
		}
		
		rd.removeDuplicateElement();
		System.out.println();
		rd.duplicateElements();
	}
	
	static void hello() {
		System.out.println("Medium");
	}
	
	public void removeDuplicateElement() {
		Arrays.sort(arr);
		int j = 0;
		int[] tmp = new int[arr.length];
		
		for(int i=0; i < arr.length - 1; i++) {
			if(arr[i] != arr[i + 1]) {
				tmp[j++] = arr[i];
			}
			
		}
		tmp[j++] = arr[arr.length - 1];
		
		System.out.print("[");
		for(int i=0; i < j; i++) {
			String comma = i < j ? ", " : "";
			arr[i] = tmp[i];
			System.out.print(arr[i] + comma);
		}
		System.out.print("]");
		
	}
}
