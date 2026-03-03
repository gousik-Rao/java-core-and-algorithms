package pack.Enumms;

public class Basic {
	enum Week {
		Monday, Tuesday, Wednesday, Thursday, Friday, Saturday, Sunday;
//		These are enum constants
//		Each of them are internally public ,static and final.
//		Since it is final we can't create child enums.
//		Type is week
		
//		Constructor, but can't instantiate it
		Week() {
			System.out.println("Called for " + this);
		}
	}
	
	public static void main(String[] args) {
		Week week = Week.Saturday;
		
//		also iterate over the enum constants
//		for(Week day: Week.values()) {
//			System.out.println(day);
//		}
		System.out.println(week.compareTo(Week.Friday));
		System.out.println(week.ordinal()); // Gives the position of the enum in its declaration
	}
}
