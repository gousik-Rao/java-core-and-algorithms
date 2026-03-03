package pack.FullStack.BasicProblems;

public class Fsecond {

	static int a = 10;
	static boolean f = false;
	
	static {
		int a = 12;
		if(m1()) {
			System.out.println(a);
		}else {
			System.out.println(Fsecond.a);
		}
	}
	
	public static boolean m1() {
		return 37 < 23;
	}
	
	public static void main(String[] arg) {
		Ffirst ff = new Ffirst();
		ff = new Ffirst();
		ff.m2();
		System.out.println("It is second class main");
	}
}
