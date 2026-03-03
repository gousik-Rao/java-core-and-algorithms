package pack.FullStack.BasicAdvance.Arrays.Single;

import static java.lang.StringTemplate.STR;
import java.util.Arrays;
import java.util.Scanner;

@SuppressWarnings({ "preview", "unused" })

class LeftRotate extends ElementFrequency{
	public static void main(String[] args) {
//		LeftRotate l = new LeftRotate();
		
		// Initialization of array, which is declared in the JavaArrays class
		arr = new int[5];
		
		System.out.println(STR."Enter \{arr.length} values: ");
		for(int i=0; i < arr.length; i++) {
			arr[i] = s.nextInt();
		}
//		System.out.print("Left rotated array: ");
//		l.leftRotate();
		
	}
	
	public void leftRotate() {
		System.out.print("Enter number of rotations: ");
		byte b = s.nextByte();
		for(int k = 0; k < b; k++) {
			int first = arr[0];

			for(int i=0; i < arr.length; i++) {
				if(i == arr.length - 1) {
					arr[i] = first;
				}
				else {
					arr[i] = arr[i + 1];
				}
			}
		}
		System.out.print(Arrays.toString(arr));
	}
}

