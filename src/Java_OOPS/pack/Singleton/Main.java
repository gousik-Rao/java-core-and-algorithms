package pack.Singleton;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class Main {

	@SuppressWarnings("unused")
	public static void main(String[] args) {
		  	Singleton obj1 = Singleton.getInstance();

	        Singleton obj2 = Singleton.getInstance();

	        Singleton obj3 = Singleton.getInstance();
//
//	        // all 3 ref variables are pointing to just one object
//
//	      //  A a = new A(10, "Kunal");
//	      //  a.getNum();
//	        
//	        prints the hashcode for of the object
//	        System.out.println(Singleton.instance.hashCode());
//	        System.out.println(obj1.hashCode());
//	        System.out.println(obj2.hashCode());
	
	        Single obj = Single.getInstance();
//	        Single object = new Single();
	        System.out.println(obj.hashCode());
//	        System.out.println(Single.obj.hashCode());
//	        System.out.println(obj == object); 
	}

}

class Single{
	private static Single obj;
	private Single(){}
	static public Single getInstance() {
		boolean op = false;
		try {
			BufferedWriter writer = new BufferedWriter(new FileWriter("Output.txt"));
			writer.write("Instance created Successfully");
			op = true;
			writer.close();
		}catch(IOException ir) {
			op = false;
			System.out.println("Error creating a file !!");
		}finally {
			System.out.println("Operation " + (op == true ? "Successful" : "Failed"));
		}
		
		if(obj == null) {
			obj = new Single();
		}
		
		return obj;
	}
}