package pack.Recursion;

public class Main {
	public static void main(String[] args) {
		for (int i = 0; i < 20; i++) {
			System.out.println(fiboFormula(i));
		}
	}
	
	
	static int fibo(int number) {
//		Base condition
		if(number < 2)
			return number;
		return fibo(number - 1) + fibo(number - 2);
	}
	
	static long fiboFormula(int number) {
//		Formula for nth Fibonacci number
		double sqrt = Math.sqrt(5);
		double phi = (1 + sqrt) / 2;
		return Math.round(Math.pow(phi, number));                        
	}
	
	static void printNumber(int number) {
		System.out.println(number);
		if(number < 5)
			printNumber(++number);
	}
}
  