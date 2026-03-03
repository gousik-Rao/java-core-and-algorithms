package pack.FullStack.Advanced.Collections;

@FunctionalInterface // Only one ABSTRACT METHOD
public interface Interface2 {
	abstract void one();
	default void two() {}
	static void three() {}
	
	@SuppressWarnings("unused")
	private void four() {}
}
