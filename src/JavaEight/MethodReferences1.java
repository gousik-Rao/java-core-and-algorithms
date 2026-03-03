package pack.FullStack.BasicAdvance.JavaEight;

public class MethodReferences {
	public static void main(String[] args) {
//		Reference for static methods
		Referenceable rf = MethodReferences :: staticMethodReference; // The method is static so we use class name here
		rf.say();
		
//		Reference for non-static methods
		MethodReferences mr = new MethodReferences();
		Referenceable rfn = mr :: nonStaticMethodReference; // Since the method is not static we can use the object reference here
		rfn.say();
	}
	
	public static void staticMethodReference() {
		System.out.println("Hello Everyone! I'm Dr.Doom");
	}
	
//	Reference for non-static methods
	
	public void nonStaticMethodReference() {
		System.out.println("Referencing a Non static method to a abstract method in an Interface");
	}
}

interface Referenceable {
	void say();
}