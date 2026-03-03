package pack.Polymorphism;

public class Numbers {
	
	double sum(double a,int b) {
		return a+b;
	}
	
//	int sum(int a,int b) {
//		return a-b;
//	}
	
	int sum(int a,int b,int c) {
		return c=a+b;
	}
	
	String sum(String a,int b) {
		return "a"+b;
	}
	
	String sum(int a,String b) {
		return "a"+b;
	}
	
	public static void main(String[] args) {
		Numbers obj = new Numbers();
		
		System.out.println(obj.sum(3.0, 3));
		obj.sum(1,2,3);
//		obj.sum();
		
	}
	
}
