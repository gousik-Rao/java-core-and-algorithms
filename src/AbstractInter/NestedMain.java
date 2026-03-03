package pack.AbstractInter;

public class NestedMain implements NestedInterfaces{
	
	public static void main(String[] args) {
		Inners inner = new Inners();
		inner.hello();
		
		Nest n = new Nest();
		System.out.println(n.isOdd(5));
	}
	
	protected interface Nested{
		boolean isOdd(int num);
		default void display() {
			System.out.println("Hello World");
		}
	}
	
//	abstract class One{} Class can have abstract inner classes
}

class Nest implements NestedMain.Nested {
	@Override
	public boolean isOdd(int num){
		display();
		if(num % 2 == 0) {
			return false;
		}else {
			return true;
		}
		
//		return (num & 1) == 1; // Bitwise operation ??
	}
}