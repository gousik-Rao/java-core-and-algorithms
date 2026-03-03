package pack.FullStack.BasicAdvance.Arrays.Single;

import java.util.Arrays;

@SuppressWarnings("unused")
public class RightRotate extends SumOfElements{

	public static void main(String[] arg) {
//		RightRotate rr = new RightRotate();
		
		// Initialization of array, which is declared in the JavaArrays class
		arr = new int[6];
		
		System.out.print("Enter values of the array: ");
		for(int i = 0; i < arr.length; i++) {
			arr[i] = s.nextInt();
		}
		
		
//		System.out.println(Arrays.toString(rr.rightRotate()));
	}
	
	
	public int[] rightRotate() {
		System.out.println("How many times you need to rotate: ");
		byte rotate = (byte) s.nextInt(); // Narrow type-casting/9
		
		for(int i=1; i <= rotate; i++) {
			int last = arr[arr.length - 1];
			
			for(int j = arr.length - 1; j >= 0; j--) {
				if(j == 0) {
					arr[j] = last;
				}else {
					arr[j] = arr[j-1];
				}
			}
		}
		return arr;
	}
}
