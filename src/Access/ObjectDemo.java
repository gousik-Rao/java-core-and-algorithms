package pack.Access;

public class ObjectDemo extends Object{

	@Override
	public String toString() {
		return super.toString();
	}
	
	@SuppressWarnings("removal")
	@Override
	public void finalize() throws Throwable{
		super.finalize();
	}
	
	@Override
	public int hashCode() {
		return super.hashCode();
	}
	
	@Override
	public boolean equals(Object obj) {
		return this.num == ((ObjectDemo)obj).num;
	}
	
	@Override
	public Object clone() throws CloneNotSupportedException{
		return super.clone();
	}
//	Other methods are declared as final in the Object class so can't be overridden
/*
 	getClass(), wait(), notify(), notifyAll().
 */
	int num;
	double gpa;
	public ObjectDemo(int num, double gpa) {
		this.num = num;
		this.gpa = gpa;
	}
	
	public static void main(String[] arg) {
		ObjectDemo obj = new ObjectDemo(34, 11.34);
		ObjectDemo obj2 = new ObjectDemo(34, 11.34);
		
		System.out.println(obj.getClass());
//		
//		if(obj == obj2) { // checks only the reference obj1 and obj2 is same or not
//			System.out.println("Hello Objects");
//		}
//		
//		if(obj.equals(obj2)) { // checks the exact value in the reference
//			System.out.println("Hello Equal objects");
//		}
		
		

		System.out.println(obj);
		System.out.println(obj2);
	}
	
}


