package pack.FullStack.BasicProblems;

public class CustomerDetails {
	String name, location;
	int id;
	long number ;
	boolean isAlive;
	char gender;
	
	public static void main(String[] arg) {
		System.out.println("Customer Details\n");
	
		CustomerDetails dc = new CustomerDetails();
		
		dc.name = "Gousik";
		dc.location = "KK";
		dc.id = 102058;
		dc.number = 8967452301l;
		dc.isAlive = true;
		dc.gender = 'M';
		
		
		System.out.println("Customer name : " + dc.name);
		System.out.println("Customer location : " + dc.location);
		System.out.println("Customer ID : " + dc.id);
		System.out.println("Customer number : " + dc.number);
		System.out.println("Customer is alive ! : " + dc.isAlive);
		System.out.println("Customer gender : " + dc.gender);

	}
}
