package pack.FullStack.BasicAdvance.OOPS;

import java.util.Scanner;

public class BufferValue {
	static Scanner s = new Scanner(System.in);

	@SuppressWarnings("unused")
	public static void main(String[] args) {
		BufferValue bf = new BufferValue();
		try{
			System.out.println("Enter int value: ");
			int cv = s.nextInt();
		}catch(Exception e){
			bf.method();
		} finally {}
		
		
		
		
		s.close();
	}
	
	void method() {
//		s.nextLine();

		System.out.println("Enter a string: ");
		String str = s.nextLine();
		System.out.println("Enter int value: ");
		int x = s.nextInt();
		s.nextLine();
		System.out.println(x + " " + str);

	}
}
