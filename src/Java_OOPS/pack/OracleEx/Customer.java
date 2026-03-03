package pack.OracleEx;

public class Customer {
	private String name, size;
	private Clothing[] items;

	public Customer(String name, int measurement) {
		super();
		this.name = name;
		setSize(measurement);
	}

	public void addItems(Clothing[] items) {
		this.items = items;
	}

	public Clothing[] getItems() {
		return items;
	}

	public double getTotalClothingCost() {

		double total = 0.0;

		for (Clothing item : items) {
			System.out.println(item.getDescription() + ", " + item.getPrice() + ", " + item.getSize());

//			if(c1.getSize().equals(item.getSize())) {
			total += (item.getPrice());

//				total = total + total * tax;

//				if(total > 15) break;
//			}
		}
		return total;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getSize() {
		return size;
	}

	public void setSize(String size) {
		this.size = size;
	}

	public void setSize(int measurement) {
		switch (measurement) {
		case 1, 2, 3 -> setSize("S");
		case 4, 5, 6 -> setSize("M");
		case 7, 8, 9 -> setSize("L");
		default -> setSize("XL");
		}
	}
}
