package pack.ObjectCloning;

import java.util.Arrays;

public class Main {
	public static void main(String[] args) throws CloneNotSupportedException {
		Human captainAmerica = new Human(175, "Steve Roggers");
//		Human USAgent = new Human(captainAmerica);
		
		Human USAgent = (Human) captainAmerica.clone();
//		Objects cloned !!
		
		System.out.println(captainAmerica.name);
		USAgent.name = "John Walker";
		USAgent.age = 45;
		System.out.println(USAgent.name);
		
		
		USAgent.arrr[0] = 90;
		System.out.println(Arrays.toString(USAgent.arrr));

		System.out.println(Arrays.toString(captainAmerica.arrr));

	}
}
