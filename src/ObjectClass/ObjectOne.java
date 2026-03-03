package pack.FullStack.Advanced.ObjectClass;


public class ObjectOne extends Object implements Cloneable{
	
	public static void main(String[] port) throws CloneNotSupportedException {
		ObjectOne obj = new ObjectOne();
		
		System.out.println(obj);
		System.out.println(obj.hashCode()); // hashCode() method which returns a interger for the object
		
		String s = new String("Kelok");
		String s1 = "Kelok";
		System.out.println(s == s1);
		System.out.println(s.equals(s1)); // equals() method comparing the actual values of the objects and not the reference

//		obj.a = 10;
//		ObjectOne ob = new ObjectOne();
//		System.out.println(ob.a);
//		System.out.println(obj.a);
//
//		ob.a = 30;
//		System.out.println(ob.a);
		
//		obj.a = 30;
//		ObjectOne objt = obj; // Here we assign the obj reference to the objt.
//		System.out.println(obj.a);
//		System.out.println(objt.a);
//		objt.a = 40; // Both object points to same reference so 
					 // if one object performs any change then it will affect other object also
//		System.out.println(obj.a);
		
		ObjectOne one = new ObjectOne();
		one.a = 100;
		ObjectOne two = (ObjectOne) one.clone(); // This clone the one object and assigns the clone to two and 
												 // after this line both one and two are separate objects
		System.out.println(one.a + " " + two.a);
		one.a = 20;
		two.a = 200;
		System.out.println(one.a + " " + two.a);

		System.out.println(s.getClass().getName() + "@" + Integer.toHexString(s.hashCode()));
	}
	int a;
	
	
	
	
	
	
	
	
//	To string method which is being overridden from the Object class
	public String toString() {
		System.out.println("Overriden toString()");
		return super.toString();
	}
	
//	Overridden equals() method
	public boolean equals(Object ob) {
		System.out.println("Overriden equals()");
		return super.equals(ob);
	}
	
//	Overridden hashCode() method
	public int hashCode() {
		System.out.println("Overriden hashCode()");
		return super.hashCode();
	}
	
//	Overridden clone() method
	public Object clone() throws CloneNotSupportedException{
		System.out.println("Overriden clone()");
		return super.clone();
	}
	
//	Overriden finalize() method
	@SuppressWarnings("removal")
	public void finalize() throws Throwable {
		super.finalize();
	}
	
/*	Note: Other 4 methods
	
		wait()
		notify()
		notifyAll()
		getClass()
	
	all these methods are final so we can't override

*/
}
