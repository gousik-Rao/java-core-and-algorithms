package pack.Collections.Comparing;

import java.util.Arrays;

public class Main {
	public static void main(String[] args) {
		Person gousik = new Person(57, 89.56f);
		Person rahul = new Person(78, 85.56f);
		Person sachin = new Person(50, 95.56f);
		Person curran = new Person(60, 75.56f);
		Person jessin = new Person(50, 55.0f);

		Person[] list = {rahul, sachin, jessin, curran, gousik};
		
		Arrays.sort(list);
		System.out.println(Arrays.toString(list));
		// The sort() method by default takes the first index and compares them
		Arrays.sort(list, (o, u) -> (int) (o.rollNo - u.rollNo)); // compare(T o, T u) method
		System.out.println(Arrays.toString(list));

//		if(gousik.compareTo(rahul) < 0) {
//			System.out.println("Rahul has more marks!!");
//		}else {
//			System.out.println("Gousik has more marks!!");
//		}
	}
	
}
