package pack.Inheritance;

public class BoxWeight extends Box{

	double weight;
	
	// default constructor
	public BoxWeight(){
		this.weight=11;
	}
	
	// copy constructor passing object reference to a constructor
	BoxWeight (BoxWeight other) {
	    super(other);
	    this.weight = other.weight;
	}
	
	// parameterized constructor
	public BoxWeight(double l,double w,double h,double weight){
		super(l,w,h); // It calls the parent class constructor!!
        // Used to initialize values present in parent class
		System.out.println("1st or second");
		System.out.println("H: "+super.h);
	}
	
	// parameterized constructor
	public BoxWeight(double side,double weight){
		super();
		this.weight=weight;
	}
	
}
