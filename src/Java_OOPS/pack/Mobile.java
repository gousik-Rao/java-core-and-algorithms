package pack.FullStack.BasicAdvance.OOPS;

public class Mobile {
	String name;
	String colour;
	String ram;
	double price;


	Sim slot;

	Mobile(String name, String colour, double price, String ram) {
		this.colour = colour;
		this.name = name;
		this.price = price;
		this.ram = ram;
	}

	public void insertSim(Sim slot) {
		if(this.slot == null) {
			this.slot = slot;
			System.out.println("Sim inserted Succesfully");
		}
		else {
			System.out.println("Already Sim Inserted");
		}
	}
	
	public void removeSim(){
		if (this.slot != null)
		{
			this.slot = null;
			System.out.println("Sim removed Successfully");
		}
		else {
			System.out.println("There is no sim to Remove");
		}
	}

	public boolean simPresent() {
		if (this.slot == null) {
			return false;
		} else {
			return true;
		}
	}

	public void detailOfMobile() {

		System.out.println("Brand : " + name);
		System.out.println("Price : " + price);
		System.out.println("Color : " + colour);
		System.out.println("RAM   : " + ram);

	}

}