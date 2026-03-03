package pack.FullStack.BasicProblems;

public class PatternPrblm2 {
	int t;
	public PatternPrblm2(int t) {
		this.t = t;
	}
	
	// First Pattern : print 1,2,3 in rows
	public void pattern1() {
		for(int i=1; i < t; i++) {
			for(int j=0; j < t; j++) {
				System.out.print(i);
			}
			System.out.println();
		}
	}
	
	// Second Pattern : print 1,2,3 in columns
	public void pattern2() {
		for(int i=1; i < t; i++) {
			for(int j=1; j < t; j++) {
				System.out.print(j);
				
			}
			System.out.println();
		}
	}
	
	// Third Pattern : print 1, 2, 3 in columns but in triangle shape
	public void pattern3() {
		for(int i=1; i <= t; i++) {
			for(int j=1; j < i; j++) {
				System.out.print(j);
			}
			System.out.println();
		}
	}
	
	
	// Fourth pattern : print 1, 2, 3 in diagnols
	public void pattern4() {
		for(int i=1; i < t-1; i++) {
			for(int j=0; j < t; j++) {
				if(i+j == t - 1 || i == j) {
					System.out.print(i+" ");
				}else {
					System.out.print("  ");
				}
				
			}
			System.out.println();
		}
	}
	
	// Fifth pattern : print A at the main diagnol
	public void pattern5() {
		for(int i=1; i <= t; i++) {
			for(int j=1; j <= t; j++) {
				if(i == j) {
					System.out.print("A ");
				}else {
					System.out.print(i+ " ");
				}
			}
			System.out.println();
		}
	}
	
	
	// Sixth Pattern print alternate values 1 A 3 B 5 ...
	public void alternate() {
		char ch = 'A';
		for(int i=1; i < t; i++) {
			for(int j = 1; j < t; j++) {
				if(j % 2 == 0 && i % 2 != 0) {
					System.out.print(ch + " ");
				}else if(i % 2 == 0 && j % 2 != 0){
					System.out.print(ch + " ");
				}else {
					System.out.print(j + " ");
				}
				ch++;
			}
			System.out.println();
			ch = 'A';
		}
	}
	
	// Pattern for rotating the numbers
	public void rotateNumbers() {
		String str = "12345";
		for(int i=0; i < str.length()-1; i++) {
			System.out.println(str);
			str = str.substring(1) + str.charAt(0);
		}
	}
	
	
	// Character pattern
	public void chPattern() {
		char ch = 'A';
		for(int i=0; i < t; i++) {
			for(int k=0; k <= i; k++) {
				System.out.print(" ");
			}
			for(int j=t-1; j > i; j--) {
				System.out.print(ch+" ");
			}
			ch++;
			System.out.println();
		}
	}
	
	// X pattern with characters
	public void chX() {
		char ch = 'A';
		for(int i=0; i < t; i++) {
			for(int j=0; j <= t; j++) {
				if(i == j || i+j == t-1) {
					System.out.print(ch);
				}else {
					System.out.print(" ");
				}
			}
			ch++;
			System.out.println();
		}
	}
	
	// Main Method
	public static void main(String[] args) {
		
		PatternPrblm2 p1 = new PatternPrblm2(5);
		
//		p1.pattern1();
//		p1.pattern2();
//		p1.pattern3();
//		p1.pattern4();
//		p1.pattern5();
//		p1.alternate();
//		p1.rotateNumbers();
//		p1.chPattern();
		p1.chX();
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
