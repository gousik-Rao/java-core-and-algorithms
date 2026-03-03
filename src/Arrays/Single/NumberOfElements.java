package pack.FullStack.BasicAdvance.Arrays.Single;

public class NumberOfElements extends LargestElement{

	public static void main(String[] arg) {
//		NumberOfElements ne = new NumberOfElements();
		
		// Initialization of array, which is declared in the JavaArrays class
		arr = new int[6];
		
		System.out.print("Enter values of the array: ");
		for(int i = 0; i < arr.length; i++) {
			arr[i] = s.nextInt();
		}
		
//		ne.numberOfElements();
	}
	
	
	public void numberOfElements() {
		System.out.println("Number of element in the array: " + arr.length);
		
		// OR //
	}
}
