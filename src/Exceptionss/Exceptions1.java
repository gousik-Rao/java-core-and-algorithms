package pack.FullStack.BasicAdvance.Exceptionss;


public class Exceptions1 {

	public static void main(String[] arg) {
		
		try {
			int a = 10, b = 0;
			System.out.println(a / b);
		}catch(Exception ae) {
			System.out.println(ae);
		}finally {
			System.out.println("Finally Block");
		}
		
		int a = 10, b = 0;
		if(a != b) {
			throw new ArithmeticException("Why Bro");
		}else {
			System.out.println("Good to Go!!");
		}
		
	}
}
