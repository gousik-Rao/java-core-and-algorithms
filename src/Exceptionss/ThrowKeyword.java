package pack.FullStack.Advanced.Exceptionss;

public class ThrowKeyword {
	public static void main(String[] arg) {
		int age = 10;
		if(age >= 18) {
			
		}else {
//			try {
				throw new UserDefinedExceptions("Age is not Valid"); // Throw new exception explicitly
//			}catch(NullPointerException e) {
//				System.out.println(e);
//			}
		}
	}
}
