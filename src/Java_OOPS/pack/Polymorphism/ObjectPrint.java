package pack.Polymorphism;

public class ObjectPrint {
	int num;
	public ObjectPrint(int num) {
		this.num=num;
	}
	
	int print() {
		
		return num;
	}
//	@Override
//	 public String toString() {
//		 return "Object Print "
//		 		+ "Num :"+num;
//	 }
	public static void main(String[] args) {
		ObjectPrint o = new ObjectPrint(50);
		System.out.println(o);
		System.out.println(o.getClass().getCanonicalName() + "@" + Integer.toHexString(o.hashCode()));
	}
}
