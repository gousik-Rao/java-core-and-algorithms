package pack.FullStack.Advanced.Collections;

@FunctionalInterface
interface Interface{
	abstract void one();
//	abstract void five();
	default void two() { four();System.out.println("Interface 1"); }
	static void three() {}
	private void four() {}
}