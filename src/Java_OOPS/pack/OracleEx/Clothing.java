package pack.OracleEx;

public class Clothing implements Comparable<Clothing>{
	private String description, size = "M";
	private double price;
	public static final double MIN_PRICE = 10, TAX = 0.2;

	//	Constructor
	public Clothing(String description, double price, String size) {
		super();
		this.description = description;
		this.price = price;
		this.size = size;
	}
	
	public String getDescription() {
		return description;
	}
	
	public void setDescription(String description) {
		this.description = description;
	}
	
	public String getSize() {
		return size;
	}
	
	public void setSize(String size) {
		this.size = size;
	}
	
	public double getPrice() {
		return price + (price * TAX);
	}
	
	public void setPrice(double price) {
			this.price = price > MIN_PRICE ? price : MIN_PRICE;
	}
	
	@Override
	public String toString() {
		return "\nClothing [Description= " + getDescription() + ", Size= " + getSize() + ", Price= " + getPrice() + "]";
	}

	@Override
	public int compareTo(Clothing o) {
		return this.description.compareTo(o.description);
	}
}
