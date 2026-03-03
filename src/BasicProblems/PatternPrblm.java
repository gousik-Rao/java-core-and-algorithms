package pack.FullStack.BasicProblems;

public class PatternPrblm {
	int num;
	public PatternPrblm(int num) {
		this.num=num;
	}
	
	
	// Slant line
	public void slantLine() {
		for(int i=0; i < num; i++) {
			for(int j=0; j <= i; j++) {
				if(i == j) {
					System.out.print("*");
				}
				else {
					System.out.print("  ");
				}
				
			}
			System.out.println();
		}
	}
	
	// Reverse slant line
	public void revSlantLine() {
		for(int i=0; i < num; i++) {
			for(int j=0; j <= num; j++) {
				if(i+j == num-1) {
					System.out.print("*");
				}
				else {
					System.out.print("  ");
				}
			}
			System.out.println();
		}
	}
	
	// Hollow Rectangle
	public void hollowRect() {
		for(int i=0; i < num; i++) {
			for(int j=0; j < num ; j++) {
				if(i == 0 || i == num - 1) {
					System.out.print("*");
				}else if(j == 0 || j == num - 1){
					System.out.print("*");
				}
				else {
					System.out.print(" ");
				}
			}
			System.out.println();
		}
	}
	
	// X - pattern
	public void x(){
		for(int i=0; i < num ; i++) {
			for(int j=0; j < num; j++) {
				
				if(i+j == num-1 || i == j) {
					System.out.print("*");
				}else {
					System.out.print(" ");
				}
				
			}
			System.out.println();
		}
		
	}
	
	// X within a rectangle
	public void rectangleX() {
		for(int i=0; i < num; i++) {
			for(int j=0; j < num; j++) {
				if(i+j == num-1 || i == j || i == 0 || i == num-1 || j == 0 || j == num-1) {
					System.out.print("* ");
				}else {
					System.out.print("  ");
				}
			}
			System.out.println();
		}
	}
	
	// Top hollow pattern
	public void topH() {
		for(int i=0; i < num; i++) {
			for(int j=0; j < num; j++) {
				if(i >= j || j+i >= num-1) {
					System.out.print("* ");
				}

				else {
					System.out.print("  ");
				}

			}
			System.out.println();
		}
		
	}
	
	// Center line separate
	public void centerCrossLine() {
		for(int i=0; i < num; i++) {
			for(int j=0; j < num; j++) {
				if(i == j || i+j == num-1|| j == 0 || j == num-1) {
					System.out.print("*");
				}
				else {
					System.out.print(" ");
				}
			}
			System.out.println();
		}
	}
	
	// Hollow X in a rectangle
	public void hollowX() {
		for(int i=0; i < num; i++) {
			for(int j=0; j < num; j++) {
				if(i != j && num-1 != i+j) {
					System.out.print("*");
				}

				else {
					System.out.print(" ");
				}

			}
			System.out.println();
		}
		
	}
	
	
	public static void main(String[] arg) {
		
		PatternPrblm pt = new PatternPrblm(7);
		
//		pt.slantLine();
//		pt.revSlantLine();
//		pt.hollowRect();
//		pt.x();
//		pt.rectangleX();
		pt.topH();
//		pt.centerCrossLine();
//		pt.hollowX();
	}
	
	
	
	
	
	
}
