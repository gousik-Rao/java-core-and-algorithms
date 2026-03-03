package pack.Access;

import java.net.*;

@SuppressWarnings("unused")
public class SubClass extends A{

	public SubClass(int num, String name) {
		super(num, name);
	}
	
	public static void main(String[] args) {
		SubClass s = new SubClass(45 , "GK");
		System.out.println(s.getNum());
		
		System.out.println(s instanceof Object);
//		System.out.println(s.n);
	}
	
	

}
//
//class SubSubClass extends A{
//
//	public SubSubClass(int num, String name) {
//		super(num, name);
//		
//	}
//	public static void main(String[] args) {
//		SubClass s = new SubClass(50 , "A2d");
//		System.out.println(s.num);
//	}
//	
//}
//class SubClass2 extends A{
//
//	protected int n; // dangerous it can be accessed by other classes in the package
//	public SubClass2(int num, String name) {
//		super(num, name);
//		
//	}
//	
//	public static void main(String[] args) {
//		SubClass s = new SubClass(60 , "MG");
//		System.out.println(s.num);
//	}
//
//}