package pack.FullStack.Advanced.Collections;

import java.util.HashMap;
import java.util.Map;

public class NewTask {
	public static void main(String[] args) {
		Map<Integer, String> map1 = new HashMap<>();
		map1.put(1, "Mobile");
		map1.put(2, "Laptop");
		map1.put(3, "Tablet");
		
		Map<Integer, Device> map2 = new HashMap<>();
		map2.put(1, new Device(30000l, "Nokia"));
		map2.put(2, new Device(245000l, "Lenovo"));
		map2.put(3, new Device(45000l, "Samsung"));
		
		System.out.println(map2);
	}
}

class Device{
	Long price;
	String brand;
	public Device(Long price, String device) {
		super();
		this.price = price;
		this.brand = device;
	}
	
	@Override
	public String toString() {
		return price + ", " + brand + "\n";
	}
}