package pack.FullStack.BasicAdvance.Arrays.Multi;

import java.util.Arrays;

@SuppressWarnings("unused")
public class ProductOfTwoMatrix extends SumOfTwoMatrix{

	public int row1, col1, row2, col2;
	public static void main(String[] arg) {
		ProductOfTwoMatrix pm = new ProductOfTwoMatrix();
		
		
		
		System.out.print("Enter row value for 1st array: ");
		pm.row1 = s.nextInt();
		System.out.print("Enter column value for 1st array: ");
		pm.col1 = s.nextInt();
		
		pm.mat1 = new int[pm.row1][pm.col1]; // Initialization
		
		System.out.print("Enter row value for 2nd array: ");
		pm.row2 = s.nextInt();
		System.out.print("Enter column value for 2nd array: ");
		pm.col2 = s.nextInt();
		
		pm.mat2 = new int[pm.row2][pm.col2]; // Initialization
		
		if(pm.row2 == pm.col1) {
			// 1st matrix population
			System.out.println("Enter values of 1st matrix: ");
			for(int i=0; i < pm.row1; i++) {
				for(int j=0; j < pm.col1; j++) {
					pm.mat1[i][j] = s.nextInt();
				}
			}
			
			// 2st matrix population
			System.out.println("Enter values of 2nd matrix: ");
			for(int i=0; i < pm.row2; i++) {
				for(int j=0; j < pm.col2; j++) {
					pm.mat2[i][j] = s.nextInt();
				}
			}
			
//			int[][] product = pm.productOfTwoMatrix(pm.mat1, pm.mat2);
//			
//			// Printing the resultant array
//			for(int[] ch : product) {
//				System.out.println(Arrays.toString(ch));
//			}
//		}else {
//			System.out.println("");
//			throw new IllegalArgumentException("The column value of 1st matrix and the row value of 2nd matrix \nare not the same, hence matrix multiplication is not possible");
		}
		
	}
	
	// Finding the product of two matrices
	public int[][] productOfTwoMatrix(int[][] mat1, int[][] mat2) {
		int[][] prod = new int[row1][col2];
		
		for(int i=0; i < row1; i++) {
			for(int j = 0; j < col2; j++) {
				for(int k=0; k < col1; k++) {
					prod[i][j] += mat1[i][k] * mat2[k][j];
				}
			}
		}
		
		
		
		return prod;
	}
}




















