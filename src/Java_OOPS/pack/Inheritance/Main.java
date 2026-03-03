package pack.Inheritance;

import pack.Access.A;

public class Main extends A{
	public Main(int num, String name) {
		super(num, name);
		
	}
	
	public static void main(String[] args) {
		Main m = new Main(20, "Gsk");
		int num = m.getNum();
		System.out.println(num);
//	        Box box1 = new Box(4.6, 7.9, 9.9);
//	        box1.getL();
//	        Box box2 = new Box();
//	        System.out.println(box1.w + " " + box2.h);
//
//	        BoxWeight box3 = new BoxWeight();
//	        BoxWeight box4 = new BoxWeight(2, 3, 4, 8);
//	        System.out.println(box3.h + " " + "\nWeight: "+box3.weight);

//
//	        Box box5 = new BoxWeight(2, 3, 4, 8);
//	        
//	        System.out.println("W: "+box5.w);
//	        double l=box5.getL();
//	        System.out.println("L: "+l);

	        // there are many variables in both parent and child classes
	        // you are given access to variables that are in the ref type i.e. BoxWeight
	        // hence, you should have access to 'weight variable'
	        // this also means, that the ones you are trying to access should be initialised
	        // but here, when the obj itself is of type parent class, how will you call the constructor of child class
	        // this is why error
	        //BoxWeight box6 = new Box(2, 3, 4);
//	        System.out.println(box6);	        	
//	        Box.greeting();

//	        BoxWeight box = new BoxWeight();
//	        BoxWeight.greeting(); // you can inherit but you cannot override
	  
//		  	BoxPrice box=new BoxPrice(5,8,200);
		  		  
//		  Box.greeting();
		  
		  BoxWeight box = new BoxWeight();
		  
		  box.greeting();
	  
	  
	  }
	
}
