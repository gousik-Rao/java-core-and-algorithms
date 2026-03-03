package pack.FullStack.BasicAdvance.Arrays.Single;

public class LargestElement extends EvenElements{
	public static void main(String[] ag) {
//		LargestElement le = new LargestElement();
		
		// Initialization of array, which is declared in the JavaArrays class
		arr = new int[6];
		
		System.out.print("Enter values of the array: ");
		for(int i = 0; i < arr.length; i++) {
			arr[i] = s.nextInt();
		}
		
		// Largest element in an array
//		System.out.println("Largest element in the array: " + le.largestElement());
//		System.out.println("Smallest element in the array: " + le.smallestElement());

	}
	
	public int largestElement() {
		int max = Integer.MIN_VALUE;
		for(int i = 0; i < arr.length; i++) {
			if(arr[i] > max) {
				max = arr[i];
			}
		}
		return max;
	}
	
	public int smallestElement() {
		int min = Integer.MAX_VALUE;
		for(int i = 0; i < arr.length; i++) {
			if(arr[i] < min) {
				min = arr[i];
			}
		}
		return min;
	}
}
