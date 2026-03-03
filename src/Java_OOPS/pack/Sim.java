package pack.FullStack.BasicAdvance.OOPS;

public class Sim {

	String op_name;
	double price;
	String band_width;
	double call_rali;
	private long contact = 8967452301l;

	// Default constructor
	Sim() {
	}

	// Parameterized constructor
	Sim(String op_name, double price, String band_width, double call_rali) {
		this.op_name = op_name;
		this.price = price;
		this.band_width = band_width;
		this.call_rali = call_rali;
	}

	public void detailsOfSim() {
		System.out.println("The sim Name is :" + op_name);
		System.out.println("the Sim price:" + price);
		System.out.println("the Sim Bandwidth:" + band_width);
		System.out.println("the Sim Call Rate:" + call_rali);
		System.out.println("The sim Contact Number:" + getContact());

	}

	// Getter method
	public long getContact() {
		return contact;
	}

	// Setter method
	public void setContact(long contact) {
		this.contact = contact;
	}

}