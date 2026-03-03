package pack.FullStack.BasicAdvance.OOPS;


public interface Interfaces3 {
	abstract int four();
	abstract void seven();
	
	// Static method in interface 
	static void nine() {
	}
	
	default void ten() {
	}
}

abstract class Inter extends AbstractClasses implements
						Interfaces1, Interfaces2, Interfaces3{
	
	// four() and seven() are implemented from Interfaces3 
	public int four() {
		return 10;
	}
	public void seven() {
	}
	public int nine() {
		return 10;
	}
	
	// one(), two() and three() are implemented from Interfaces1
	public void one() {
	}
	public void two() {
	}
	public char three() {
		return 65;
	}
	
	// five() is implemented from Interfaces2
	public int five() {
		return 0;
	}
	
	// six() is a static method in Interfaces1 which can't be implemented but can be overriden
	public void six() {
	}
	
	// eight() is a default method in Interfaces1 which can't be implemented but it also can be overriden
	public void eight() {
	}
	
}