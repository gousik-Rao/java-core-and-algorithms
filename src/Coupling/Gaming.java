package pack.Coupling;

import java.util.Scanner;

public class Gaming {
	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		Gaming game = new Gaming();
		
		System.out.println("Welcome..");
		System.out.println("\nWhich game you want to play");
		System.out.println("\n1.Super Mario\n2.GTA 6\n3.Genshin Impact\n4.God Of War");
//		BounceBall bounceBall = new BounceBall();
//		GenshinImpact genshin = new GenshinImpact();
		outer:
		while(true) {
			
			System.out.print("\nEnter a game name (0 to exit): ");
			String userInput = s.nextLine();
			
			switch(userInput.toLowerCase()) {
			case "super mario" -> game.play(new Mario());
			case "gta 6", "gta6" -> game.play(new GTA_6());
			case "genshin impact" -> game.play(new GenshinImpact());
			case "god of war" -> game.play(new RDR());
			case "0" -> {
				System.out.println("\nThank you see you again !!");
				break outer;
			}
			default -> {
				System.out.println(userInput + " not added");
			}
			}
		}
		s.close();
	}
	
	public void play(Game game) {
		game.action();
	}
}

interface Game{
	void action();
}

class Mario implements Game{

	@Override
	public void action() {
		System.out.println("\nLets Play Super Mario...");
	}
}

class GTA_6 implements Game{

	@Override
	public void action() {
		System.out.println("\nLets Play Grand Theft Auto...");
	}
}

class GenshinImpact implements Game{
	
	@Override
	public void action() {
		System.out.println("\nLets Play Genshin Impact...");
	}
}

class RDR implements Game{
	
	@Override
	public void action() {
		System.out.println("\nLets Play RDR...");
	}
}












