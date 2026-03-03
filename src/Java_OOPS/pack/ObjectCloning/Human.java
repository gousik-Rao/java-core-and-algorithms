package pack.ObjectCloning;

public class Human implements Cloneable{
	int age;
	String name;
	int arrr[];
	
	public Human(int age, String name) {
		this.age = age;
		this.name = name;
		this.arrr = new int[] {1, 2, 3, 4, 5};
	}
	
//	@Override
//	public Object clone() throws CloneNotSupportedException{
////		This is shallow copy of the object
//		return super.clone();
//	}
	
	@Override
	public Object clone() throws CloneNotSupportedException{
//		Making the deep copy of the object
		
		Human marvel = (Human) super.clone(); // This one is a shallow copy
		
//		Making a deep copy
		marvel.arrr = new int[marvel.arrr.length];
		
		for(int i = 0; i < marvel.arrr.length; i++) {
			marvel.arrr[i] = this.arrr[i];
		}
		
		return marvel;
	}
}
