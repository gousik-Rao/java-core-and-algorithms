package pack.FullStack.BasicAdvance.OOPS;

public class WrapperClasses {
	
/*	Wrapper classes in java helps us to convert primitive data types into Object types.
 *  All primitive datatypes can be converted to Reference types 
 *  Wrapper classes are mainly used in collections
 *  
 *  --> It has 2 major concepts
 *  		* Auto - Boxing : It converts primitive types into reference types (Objects).
 *  		* Un - Boxing : It converts reference types into primitive types.
 * 
 */
	
	
	@SuppressWarnings("removal")
	public static void main(String[] rhg) {
		
//		Autoboxing --> primitive to reference type
		int a = 10;
		Integer b = Integer.valueOf(a);
		Integer c = a;
		
		System.out.println("Value of a: " + a);
		System.out.println("Value of b: " + b);
		System.out.println("Value of c: " + c);
		
		
//		Unboxing --> reference to primitive
		Integer d = new Integer(123);
		
		System.out.println("Value of d: " + d);
		
		int e = d.intValue();
		System.out.println("Value of e: " + e);
	}
}
