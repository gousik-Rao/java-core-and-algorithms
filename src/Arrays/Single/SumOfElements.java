package pack.FullStack.BasicAdvance.Arrays.Single;

public class SumOfElements extends NumberOfElements{

	public static void main(String[] args) {
//		SumOfElements sm = new SumOfElements();
		
		
		// Initialization of array, which is declared in the JavaArrays class
		arr = new int[6];
		
		System.out.print("Enter values of the array: ");
		for(int i = 0; i < arr.length; i++) {
			arr[i] = s.nextInt();
		}

		
//		System.out.println(sm.sumOfElements());
	}
	
	
	
	public int sumOfElements() {
		int sum = 0;
		for(int i=0; i < arr.length; i++) {
			sum += arr[i];
		}
		return sum;
	}
}

