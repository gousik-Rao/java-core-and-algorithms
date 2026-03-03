package pack.AbstractInter;

public class Sample extends Main implements B, A{
	@Override
	public void greet() {
		
	}
	@Override
	public void fun() {
//		To call fun() method in A
		A.super.fun();
//		To call fun() method in B
		B.super.fun();
	}
}
