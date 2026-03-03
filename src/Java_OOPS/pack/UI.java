package pack.FullStack.BasicAdvance.OOPS; 
import java.util.*;

public class UI {
	static Scanner s = new Scanner(System.in);
	static boolean b = true;
	static Mobile m = new Mobile("Xiaomi", "Vanta Black", 25000, "8GB");

	public static void main(String[] args) {
		do {
			System.out.println("\n\t\t" + "Welcome to Mobile Shop");
			System.out.println(" 1.Details of Mobile \n 2.Details of Sim\n 3.Is Sim Present\n 4.Insert Sim \n 5.Remove Sim\n 6.Exit\n");
			System.out.print("Select the Input: ");
			int x = s.nextInt();
			
			switch (x) {
			case 1 -> m.detailOfMobile();
			case 2 -> {
				if (m.simPresent()) {
					m.slot.detailsOfSim();
				} else {
					System.out.println("No sim inserted, can't display the details");
				}
			}
			case 3 -> {
				if (m.simPresent())
					System.out.println("Sim Inserted");
				else
					System.out.println("Sim not Inserted");
			}
			case 4 -> m.insertSim(new Sim("Jio", 55, "5g", 1.36)); // Late instantiation or Aggregation
			case 5 -> m.removeSim();
			case 6 -> {
				b = false;
				System.out.println("\t\t Thank You....,,");
			}
			default -> System.out.println("Check your eyes");
			
			} 
		} while (b);
	}
}