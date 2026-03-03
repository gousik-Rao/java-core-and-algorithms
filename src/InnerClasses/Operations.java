package pack.FullStack.Advanced.InnerClasses;

public class Operations {
	public static void main(String[] args) {
		Operations ops = new Operations();
		
		ops.MathOperations(5);
	}
	
	public void MathOperations(int num) {
//		Local inner class
		class FactorialCalculator {
			int factorial(int num) {
				int fact = 1;
				for(int i = 1; i <= num; i++) {
					fact *= i;
				}
				return fact;
			}
		}
		FactorialCalculator fc = new FactorialCalculator();
		System.out.println(fc.factorial(num));
	}
}
