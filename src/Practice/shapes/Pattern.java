package pack.Practice.shapes;

public class Pattern {
	int n;
	public Pattern(int n) {
		this.n = n;
	}
	public static void main(String[] arg) {
		Pattern p = new Pattern(6);
		p.centerTriangle();
	}
	
	public void centerTriangle() {
		for(int i=1; i <= n; i++) {
			for(int j=n - i; j > 0; j--) {
				System.out.print(" ");
			}
			for(int j=1; j <= i; j++) {
				System.out.print("* ");
			}
			System.out.println("");

		}
	}
}
