package pack.FullStack.BasicAdvance.OOPS;

// Abstract class
abstract class Fin {
	transient int i =10; // Why we use transient ???	
	
	// Constructor
	public Fin() {
	}
	
	// Abstract methods
	abstract public void one();
	abstract void two(); // Service Specifier
	abstract void three();
	
	// Normal methods
	public static void hello() {
		System.out.println("Non Abstract Static Method");
	}
	public void four() {
		System.out.println("Non Abstract Method");
	}
	
}



class One extends Fin{ /* If one class extends a abstract class then that class need to implement all the abstract method of that abstract class, 
						but no need to implement the normal methods */
	
	// Abstract method (Service provider)
	public void one() {
		System.out.println("Abstract method one");
	}

	void three() {
	}
	
	@Override
	void two() { // Service Provider
		System.out.println("Abstract method two in One");
	}
}

class Two extends One{
	
	// Abstract method
	@Override
	public void two() {
		System.out.println("Abstract method two Two");
	}
}





public class Abstraction {
	static void hello() {
		
	}
	
	void hell() {
		
	}
	public static void main(String[] arg) {
		One to = new Two();
		to.two(); // End user
		
		to = new One();
		to.two();
		
		// Objects can't be created for abstract classes
//		Fin fn = new Fin();
		
//		Two tp;
//		if(to instanceof Two) {
//			tp = (Two) to;
//			tp.two();
//		}
				
	}
}