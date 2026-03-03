package pack.OracleEx;

import java.net.InetAddress;
import java.net.UnknownHostException;

import io.helidon.webserver.Routing;
import io.helidon.webserver.ServerConfiguration;
import io.helidon.webserver.WebServer;

public class ShopApp {
	public static void main(String[] args) {
//		double tax = 0.2, total = 0;
		
		Customer c1 = new Customer("Pinky", 10);
//		c1.setSize("S");

//		System.out.println("Minimum Price: " + Clothing.MIN_PRICE);
		Clothing item1 = new Clothing("Blue T-Shirt", 20.9, "M");
		Clothing item2 = new Clothing("Orange T-Shirt", 10.5, "S");
		Clothing item3 = new Clothing("Green Scarf", 5, "S");
		Clothing item4 = new Clothing("Blue Jacket", 10.5, "S");
		
		Clothing[] items = {item1, item2, item3, item4};
		
		try {
			ItemList list = new ItemList(items);
			Routing routing = Routing.builder().get("/items", list).build();
			ServerConfiguration config = ServerConfiguration.builder()
					.bindAddress(InetAddress.getLocalHost())
					.port(8888).build();
			
			WebServer ws = WebServer.create(config, routing);
			ws.start();
		}catch(UnknownHostException us) {
			us.printStackTrace();
		}
		
		c1.addItems(items);
//		Arrays.sort(c1.getItems());
//		
//		System.out.println("Hello " + c1.getName());
//		System.out.println("Pinky Size: " + c1.getSize() + "\n");
//		
//		int average = 0, count = 0;
//		
//		for(Clothing item : items) {
//			System.out.println(item);
//		}
//	
//		for(Clothing item : c1.getItems()) {
//			if(item.getSize().equals("M")) {
//				count++;
//				average += item.getPrice();
//			}
//		}
//		
//		average = (count == 0) ? 0 : average / count;
//		System.out.println("\nAverage: " + average + " Count: " + count);
	}
}
