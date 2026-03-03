package pack.Exceptionss;

public class Main {
	public static void main(String[] args) {
//		try {
//			int a = 10, b = 0;
//			int c = a / b;
//			System.out.println(c);
//		}catch(RuntimeException e) {
//			System.out.println(e.getMessage());
//		}
		
		try {
			divide(10, 0);
		}catch(ArithmeticException ie) {
			System.out.println("Arithmetic Exception");
		}catch(RuntimeException rt) {
			System.out.println("Run time exception");
		}catch(Exception e) {
			System.out.println(e);
		}
	}
	
	static int divide(int a, int b) throws Exception{ // Exception Propagation
		if(b == 0) {
			throw new MyException("My custom exception");
		}
		
		return a / b;
	}
}
