package pack.FullStack.BasicAdvance.Arrays.Multi;

import java.util.Arrays;

import pack.FullStack.BasicAdvance.Arrays.Single.RemoveDuplicateElement;

public class SumOfTwoMatrix extends RemoveDuplicateElement{
	
	public int[][] mat1, mat2;
	public int row1, col;
	
	public static void main(String[] arg) {
		
		SumOfTwoMatrix smt = new SumOfTwoMatrix();
		
		
		// two matrices
		System.out.println("Enter row value for 2 arrays: ");
		smt.row1 = s.nextInt();
		System.out.println("Enter column value for 2 arrays: ");
		smt.col = s.nextInt();
		
		smt.mat1 = new int[smt.row1][smt.col];
		smt.mat2 = new int[smt.row1][smt.col];
		
		// 1st matrix initialization
		System.out.println("Enter values of 1st matrix: ");
		for(int i=0; i < smt.mat1.length; i++) {
			for(int j=0; j < smt.mat1.length; j++) {
				smt.mat1[i][j] = s.nextInt();
			}
		}
		
		// 2st matrix initialization
		System.out.println("Enter values of 2nd matrix: ");
		for(int i=0; i < smt.mat1.length; i++) {
			for(int j=0; j < smt.mat2.length; j++) {
				smt.mat2[i][j] = s.nextInt();
			}
		}

		smt.sumOfTwoMatrix();
	}
	
	
//	static void hello() { // Method shadowing as this hello() method shadows the hello() methods 
//		System.out.println("Small");
//	}
	
	
	public void sumOfTwoMatrix() {
		for(int i=0; i < row1; i++) {
			for(int j = 0; j < col; j++) {
				mat1[i][j] = mat1[i][j] + mat2[i][j];
			}
		}
		
		for(int[] a : mat1) {
			System.out.println(Arrays.toString(a));
		}
	}
	
	
	
	
	
	
	
	
	
	
	
}
