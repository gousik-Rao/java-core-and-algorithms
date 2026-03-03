package pack.FullStack.BasicAdvance.OOPS;

public interface Interfaces1 {
	
	public static final int interfaces = 0;
	final int x = 0;
	
	abstract void one();
	abstract void two();
	abstract char three();
	
	
	// Normal methods with static keywords are allowed
	public static void six() {
	}
	
	// Default methods are also allowed
	public default void eight() {
		
	}

}
