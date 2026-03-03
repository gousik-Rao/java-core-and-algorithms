package pack.Inheritance;

public class Box {
	   	private double l;
	    double h;
	    double w;
	    double weight;

	    void greeting() {
	        System.out.println("Hey, I am in Box class. Greetings!");
	    }

//	    Type 2 polymorphism{
	    public double getL() {
	        return l;
	    }

	    Box () {
	    	this.w = -1;
	        this.l = -1;
	        this.h = -1;
	    }

	    // cube
	    Box (double side) {
	        // super(); Every class in java extends the Object class implicitly
	        this.w = side;
	        this.l = side;
	        this.h = side;
	    }

	    Box(double l, double w, double h) {
	        System.out.println("Box class constructor");
	        this.l = l;
	        this.h = h;
	        this.w = w;
	    }

	    Box(Box old) {
	        this.h = old.h;
	        this.l = old.l;
	        this.w = old.w;
	    }
	    
//		}
}
