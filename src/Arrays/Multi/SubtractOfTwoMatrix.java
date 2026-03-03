package pack.FullStack.BasicAdvance.Arrays.Multi;

import java.util.Arrays;

public class SubtractOfTwoMatrix extends ProductOfTwoMatrix{

	int[][] mat1, mat2;
	
	public static void main(String[] args) {
		SubtractOfTwoMatrix sm = new SubtractOfTwoMatrix();
		
		// two matrices
		System.out.println("Enter row value for 2 arrays: ");
		sm.row1 = s.nextInt();
		System.out.println("Enter column value for 2 arrays: ");
		sm.col1 = s.nextInt();
		
		sm.mat1 = new int[sm.row1][sm.col1];
		sm.mat2 = new int[sm.row1][sm.col1];
		
		// 1st matrix initialization
		System.out.println("Enter values of 1st matrix: ");
		for(int i=0; i < sm.row1; i++) {
			for(int j=0; j < sm.col1; j++) {
				sm.mat1[i][j] = s.nextInt();
			}
		}
		
		// 2st matrix initialization
		System.out.println("Enter values of 2nd matrix: ");
		for(int i=0; i < sm.row1; i++) {
			for(int j=0; j < sm.col1; j++) {
				sm.mat2[i][j] = s.nextInt();
			}
		}

		
		if((sm.row1 * sm.col1) == (sm.row1 * sm.col1)) {
			sm.subtractOfTwoMatrix();
		}
		
	}
	
	public void subtractOfTwoMatrix() {
		int[][] sub = new int[row1][col1];
		for(int i = 0; i < row1; i++) {
			for(int  j = 0; j < col1; j++) {
				sub[i][j] = mat1[i][j] - mat2[i][j];
			}
		}
		
		for(int[] ah : sub) {
			System.out.println(Arrays.toString(ah));
		}
	}
}
