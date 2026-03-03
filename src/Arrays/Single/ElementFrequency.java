package pack.FullStack.BasicAdvance.Arrays.Single;

import java.util.ArrayList;
import java.util.Arrays;

@SuppressWarnings({"preview"})
public class ElementFrequency extends CopyArray{
	
	public static void main(String[] arg) {
//		ElementFrequency e = new ElementFrequency();
		
		// Initialization of array, which is declared in the JavaArrays class
		arr = new int[5];
		
		System.out.println(STR."Enter \{arr.length} values: ");
		for(int i=0; i < arr.length; i++) {
			arr[i] = s.nextInt();
		}
		
		// Use arraylist to keep track of the elements
		ArrayList<Integer> processed = new ArrayList<Integer>();
		for(int x : arr) {
			if(!processed.contains(x)) {
//				int count = e.elementFrequency(x);
//				String st = count <= 1 ? "time" : "times";
//				System.out.println(STR."The value '\{x}' occured \{count} \{st} in the array");
//				processed.add(x);
			}
		}
						/* OR */
		// Sort the array
		Arrays.sort(arr);
		
//		int prev = Integer.MIN_VALUE; // Take prev as min value initially
//		for(int y : arr) {
//			if(y != prev) {
//				int count = e.elementFrequency(y);
//				String str = count <= 1 ? "time" : "times";
//				System.out.println(STR."The value '\{y}' occured \{count} \{str} in the array");
//				prev = y;
//			}
//		}
	}
	
	// To find frequency of elements
	public int elementFrequency(int x){
			int count = 0;
//			int val = x;
			for(int a : arr){
				
				if(a == x) {
					count++;
				}
			}
			return count;		
	}
}
