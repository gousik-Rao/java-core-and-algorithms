package pack.Access;

public class A {
	private int num;
	private String name;
	private int[] arr;
	
	// parameterized constructor
	public A(int num, String name) {
		this.num = num;
		this.name = name;
		this.arr = new int[num];
	}

//	Getter methods !!!!!!!!!!
	public int getNum() {
		return num;
	}
	public String getName() {
		return name;
	}
//	setter methods !!!!!!!!!!!
	public void setNum(int num) {
		this.num = num;
	}
	public void setName(String name) {
		this.name = name;
	}
	
	public static void main(String[] rgse) {}
	
    public native void nativeMethod();
}
