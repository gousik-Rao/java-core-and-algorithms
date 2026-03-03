package pack.FullStack.BasicAdvance.Arrays.Multi;

public class MatrixEquality extends SubtractOfTwoMatrix{

	public static void main(String[] gousik) {
		
		MatrixEquality me = new MatrixEquality();
		
		System.out.println("Enter row value for 2 arrays: ");
		me.row1 = s.nextInt();
		System.out.println("Enter column value for 2 arrays: ");
		me.col1 = s.nextInt();
		
		me.mat1 = new int[me.row1][me.col1];
		me.mat2 = new int[me.row1][me.col1];
		
		// 1st matrix initialization
		System.out.println("Enter values of 1st matrix: ");
		for(int i=0; i < me.row1; i++) {
			for(int j=0; j < me.col1; j++) {
				me.mat1[i][j] = s.nextInt();
			}
		}
		
		// 2st matrix initialization
		System.out.println("Enter values of 2nd matrix: ");
		for(int i=0; i < me.row1; i++) {
			for(int j=0; j < me.col1; j++) {
				me.mat2[i][j] = s.nextInt();
			}
		}
		
		if(me.matrixEquality()) {
			System.out.println("The matrices are equal");
		}else {
			System.out.println("The matrices are not equal");
		}
		
		
	}
	
	
	public boolean matrixEquality() {
		int count = 0;
		for(int i = 0; i < row1; i++) {
			for(int j = 0; j < col1; j++) {
				if( !(mat1[i][j] == mat2[i][j])) {
					count++;
				}
			}
		}
		return count == 0;
	}
}
