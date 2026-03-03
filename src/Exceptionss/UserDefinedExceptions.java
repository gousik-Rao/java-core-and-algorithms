package pack.FullStack.Advanced.Exceptionss;

@SuppressWarnings("serial")
public class UserDefinedExceptions extends RuntimeException{
	public UserDefinedExceptions(String string) {
		super(string);
	}
	
	
	public static void main(String[] arg) {
		except();
		
	}
	
	
	static public void except() {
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

