package pack.FullStack.BasicAdvance.Arrays.Multi;

public class IdentityMatrix extends MatrixEquality{

	public static void main(String[] gousik) {
		IdentityMatrix im = new IdentityMatrix();
		
		System.out.println("Enter row value of matrix: ");
		im.row1 = s.nextInt();
		System.out.println("Enter column value of matrix: ");
		im.col1 = s.nextInt();
		
		im.mat1 = new int[im.row1][im.col1];
		im.mat2 = new int[im.row1][im.col1];
		
		// 1st matrix initialization
		System.out.println("Enter values of 1st matrix: ");
		for(int i=0; i < im.row1; i++) {
			for(int j=0; j < im.col1; j++) {
				im.mat1[i][j] = s.nextInt();
			}
		}
		
		if(im.identityMatrix()) {
			System.out.println("Identity Matrix");
		}else {
			System.out.println("Not an Identity Matrix");
		}
		
		
	}
	
	public boolean identityMatrix() {
		int count = 0;
		for(int row = 0; row < row1; row ++) {
			for(int col = 0; col < col1; col++) {
				if(row == col) {
					if( ! (mat1[row][col] == 1)) {
						count++;
					}
					
				}else {
					if( ! (mat1[row][col] == 0)) {
						count++;
					}
				}
			}
		}
		
		return count == 0;
	}
}























