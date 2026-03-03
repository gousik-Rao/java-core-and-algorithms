package pack.FullStack.BasicAdvance.Arrays.Single;

import pack.FullStack.BasicAdvance.Arrays.Multi.ProductOfTwoMatrix;

public class OddEvenNumber extends ProductOfTwoMatrix{

	public static void main(String[] arg) {
		OddEvenNumber on = new OddEvenNumber();
		
		System.out.println("Enter row value for 2 arrays: ");
		on.row1 = s.nextInt();
		System.out.println("Enter column value for 2 arrays: ");
		on.col = s.nextInt();
		
		on.mat1 = new int[on.row1][on.col];
		on.mat2 = new int[on.row1][on.col];
		
		// 1st matrix initialization
		System.out.println("Enter values of 1st matrix: ");
		for(int i=0; i < on.mat1.length; i++) {
			for(int j=0; j < on.mat1.length; j++) {
				on.mat1[i][j] = s.nextInt();
			}
		}
		
//		// 2st matrix initialization
//		System.out.println("Enter values of 2nd matrix: ");
//		for(int i=0; i < on.mat1.length; i++) {
//			for(int j=0; j < on.mat2.length; j++) {
//				on.mat2[i][j] = s.nextInt();
//			}
//		}
		
		
		on.oddNumber();
		System.out.println();
		on.evenNumber();
	}
	
	
	public void oddNumber() {
		System.out.print("Odd numbers in the matrix: ");
		for(int i=0; i < row1; i++) {
			for(int j = 0; j < col; j++) {
				if(mat1[i][j] % 2 != 0) {
					System.out.print(mat1[i][j] + " ");
				}
			}
		}
	}
	
	public void evenNumber() {
		System.out.print("Even numbers in the matrix: ");
		for(int i=0; i < row1; i++) {
			for(int j = 0; j < col; j++) {
				if(mat1[i][j] % 2 == 0) {
					System.out.print(mat1[i][j] + " ");
				}
			}
		}
	}
}
