package KunalAssignment;

public class CenterTriangle {

	public static void main(String[] args) {
		CenterTriangle ct = new CenterTriangle();
		
//		ct.centerTriangle(5);
//		ct.centerReverseTriangle(5);
//		ct.symmetric(5);
//		ct.alternateNumber(5);
//		ct.vPattern(5);
//		ct.numTriangle(6);
//		ct.print14(5);
//		ct.print15(5);
//		ct.print16(5);
		ct.abPrint(6);
	}
	
	void centerTriangle(int n) {
		for(int idx = 1; idx <= n; idx++) {
//			1st space
			for(int jdx = 0; jdx < n - idx; jdx++) {
				System.out.print(" ");
			}
			
//			Stars
			for(int jdx = 1; jdx < (2 * idx); jdx++) {
				System.out.print("*");
			}
			
//			2st space
			for(int jdx = 0; jdx < n - idx; jdx++) { 
				System.out.print(" ");
			}
			System.out.println();
		}
	}
	void centerReverseTriangle(int n) {
		for(int idx = 0; idx < n; idx++) {
//			1st space
			for(int jdx = 0; jdx < idx; jdx++) {
				System.out.print(" ");
			}
			
//			Stars
			for(int jdx = 0; jdx < 2 * n - (2 * idx) - 1; jdx++) {
				System.out.print("*");
			}
			
//			2st space
			for(int jdx = 0; jdx < idx; jdx++) {
				System.out.print(" ");
			}
			System.out.println();
		}
	}
	
	void symmetric(int n) {
		for(int idx = 1; idx <= 2 * n - 1; idx++) {
			
			int stars = idx > n ? 2 * n - idx : idx;

			for(int jdx = 0; jdx < stars; jdx++) {
				System.out.print("*");
			}
			System.out.println();
		}
	}

	void alternateNumber(int n) {
		int start = 1;
		for(int idx = 0; idx < n; idx++) {
			
			if(idx % 2 == 0)
				start = 1;
			else start = 0;

			for(int jdx = 0; jdx <= idx; jdx++) {
				System.out.print(start);
				start = 1 - start;
			}
			System.out.println();
		}
	}

	void vPattern(int n) {
		int space =2 * (n - 1);
		for(int idx = 1; idx <= n; idx++) {
//			Printing numbers
			for(int jdx = 1; jdx <= idx; jdx++ ) {
				System.out.print(jdx);
			}
			
//			Printing spaces
			for(int jdx = 1; jdx <= space; jdx++) {
				System.out.print(" ");
			}
			
//			Printing numbers
			for(int kdx = idx; kdx >= 1; kdx--) {
				System.out.print(kdx);
			}
			space -= 2;
			System.out.println();
		}
	}

	void numTriangle(int n) {
		int print = 1;
		for(int idx = 1; idx < n; idx++) {
			for(int jdx = 0; jdx < idx; jdx++) {
				System.out.print(print++ + " ");
			}
			System.out.println();
		}
	}

	void print14(int n) {
		for(int idx = 0; idx < n; idx ++) {
			for(char ch = 'A'; ch <= 'A' + idx; ch++) {
				System.out.print(ch);
			}
			System.out.println();
		}
	}

	void print15(int n) {
		for(int idx = 0; idx < n; idx++) {
			for(char ch = 'A'; ch <= 'A' + n - idx - 1; ch++) {
				System.out.print(ch);
			}
			System.out.println();
		}
	}

	void print16(int n) {
		char ch = 'A';
		for(int idx = 0; idx < n; idx++) {
			for(int jdx = 0; jdx <= idx; jdx++) {
				System.out.print(ch);
			}
			ch++;
			System.out.println();
		}
	}

	 void abPrint(int n) {
		 for(int idx = 0; idx < n; idx++) {
			 for(char ch = (char)((char) 'E' - idx); ch <= 'E'; ch++) {
				 System.out.print(ch + " ");
			 }
			 System.out.println();
		 }
	 }



	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
}

