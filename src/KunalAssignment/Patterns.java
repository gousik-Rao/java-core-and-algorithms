package KunalAssignment;

public class Patterns {
	int rows;
	public Patterns(int rows) {
		this.rows = rows;
	}

	// 1.Rectangle pattern
	void rectangle() {
		System.out.println("1.");
		for(int i=0; i < rows; i++) {
			for(int j=0; j < rows; j++) {
				System.out.print("*");
			}
			System.out.println(" ");
		}
	}
	
	// 2. Right angled triangle pattern
	void rightAngleTriangle() {
		System.out.println("\n2.");
		for(int i=0; i <= rows; i++) {
			for(int j=0; j <= i; j++) {
				System.out.print("*");
			}
			System.out.println("");
			
		}
		
		// Slant line
//		for(int k=0; k <= rows; k++) {
//			for(int j=0; j <= k; j++) {
//				if(j == k) {
//				System.out.print("*");
//				}else {
//					System.out.print(" ");
//				}
//			}
//			System.out.println("");
//		}
		
		// Reverse Slant line
//		for(int i=0; i < rows; i++) {
//			for(int j=0; j <= i; j++) {
//				if(j+i >= rows-1 && i >= j) {
//					System.out.print("* ");
//				}
//				else {
//					System.out.print("  ");
//				}
//			}
//			System.out.println();
//		}
		
		// New pattern
//		for(int i=0; i < rows; i++) {
//			for(int j=0; j <= i; j++) {
//				if(j+i == rows - 1) {
//					
//				}
//			}
//		}
	}
	
	// 3.Inverse right angled triangle pattern
	void inverseRightAngleTriangle() {
		System.out.println("\n3.");
		for(int i=0; i <= rows; i++) {
			for(int j=rows; j > i; j--) {
				System.out.print("*");
			}
			System.out.println("");
		}
	}
	
	// 4.Right angled triangle using numbers
	void rightTriangleNumbers() {
		System.out.println("\n4.");
		for(int i=0; i <= rows; i++) {
			for(int j=1; j <= i; j++) {
				System.out.print(j+" ");
			}
			System.out.println("");
		}
	}
	
	// 5.Fifth Pattern
	void fifthPattern() {
		System.out.println("\n5.");
		
		// for top portion
		for(int i=0; i < rows; i++) {
			for(int j=0; j <= i; j++) {
				System.out.print("*");
			}
			System.out.println("");
		}
		
		// for bottom portion
		for(int i=rows-1; i >= 0; i--) {
			for(int j=0; j <= i; j++) {
				System.out.print("*");
			}
			System.out.println("");
		}
	}
	
	// 6.Sixth pattern
	void sixthPattern() {
		System.out.println("\n6.");
		for(int i=0; i < rows; i++) {
			for(int s=rows - 1; s > i; s--) {
				System.out.print(" ");
			}
			for(int j=0; j <= i; j++) {
				System.out.print("*");
			}
			System.out.println("");
		}
	}
	
	// 7.Seventh pattern
	void seventhPattern() {
		System.out.println("\n7.");
		for(int i=0; i < rows; i++) {
			for(int k=0; k < i; k++) {
				System.out.print(" ");
			}
			for(int j=rows - 1; j >= i; j--) {
				System.out.print("*");
			}
			System.out.println("");
		}
		
	}
	
	// 8.Eighth pattern
	void eighthPattern() {
		System.out.println("\n8.");
		for(int i=0; i <= rows; i++) {
			
			for(int k = i; k < rows; k++) {
				System.out.print(" ");
			}
			
			// prints the * in odd values 1,3,5,..... 
			for(int j = 0; j < (2 * i -1); j += 1) {
				System.out.print("*");
			}
			System.out.println("");
		}
	}
	
	// 9.Ninth pattern
	void ninthPattern() {
		System.out.println("\n9.");
		for(int i = rows; i > 0; i--) {
			for(int k = rows; k > i; k--) {
				System.out.print(" ");
			}
			for(int j = 0; j < (2 * i - 1); j++) {
				System.out.print("*");;
			}
			System.out.println("");
		}
	}
	
	// 10.Tenth Pattern
	void tenthPattern() {
		System.out.println("\n10.");
		for(int i = 0; i < rows; i++) {
			for(int k = rows; k > i; k--) {
				System.out.print(" ");
			}
			for(int j = 0; j <= i; j++) {
				System.out.print("* ");
			}
			System.out.println("");
		}
	}
	
	// 11.Eleventh Pattern
	void eleventhPattern() {
		System.out.println("\n11.");
		for(int i = 0; i < rows; i++) {
			for(int k = 0; k <= i; k++) {
				System.out.print(" ");
			}
			for(int j = rows; j > i; j--) {
				System.out.print("* ");
			}
			System.out.println("");
		}
	}
	
	// 12.Pattern twelth
	void twelthPattern() {
		System.out.println("\n12.");
		
		// top portion
		for(int i = 0; i < rows; i++) {
			for(int k = 0; k <= i; k++) {
				System.out.print(" ");
			}
			for(int j = rows; j > i; j--) {
				System.out.print("* ");
			}
			System.out.println("");
		}
		
		// bottom portion
		for(int i = 0; i < rows; i++) {
			for(int k = rows; k > i; k--) {
				System.out.print(" ");
			}
			for(int j = 0; j <= i; j++) {
				System.out.print("* ");
			}
			System.out.println("");
		}
	}
	
	// 13.Thirteenth Pattern
	void thirteenthPattern() {
		System.out.println("\n13.");
		for(int i = 0; i <= rows; i++) {
			for(int k = rows; k > i; k--) {
				System.out.print(" ");
			}
			for(int j = 0; j < (2 * i - 1); j++) {
				if(j == 0 || j == (2 * i -1) - 1 || i == rows) {
					System.out.print("*");
				}
				else {
					System.out.print(" ");
				}
			}
			System.out.println("");
		}
	}

	
	// 14.Fourteenth Pattern
	void fourteenthPattern() {
		System.out.println("\n14.");
		for(int i = 0; i <= rows; i++) {
			for(int k = 0; k <= i; k++) {
				System.out.print(" ");
			}
			for(int j = rows; j >= (2 * i - 1); j--) {
				if(j == rows || j == (2 * i -1)  || i == 0) {
					System.out.print("*");
				}
				else {
					System.out.print(" ");
				}			
			}
			System.out.println("");
		}
	}
	
	
	public static void main(String[] arg) {
		Patterns p = new Patterns(5);
//		p.rectangle();
		p.rightAngleTriangle();
//		p.inverseRightAngleTriangle();
//		p.rightTriangleNumbers();
//		p.fifthPattern();
		p.sixthPattern();
		p.seventhPattern();
		p.eighthPattern();
		p.ninthPattern();
		p.tenthPattern();
		p.eleventhPattern();
		p.twelthPattern();
		p.thirteenthPattern();
		p.fourteenthPattern();
	}
	
}
