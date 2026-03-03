package pack.Collections.ArrayList;

import java.util.ArrayList;
import java.util.Scanner;

public class MultiArrays {
	public static void main(String[] arg) {
		Scanner s = new Scanner(System.in);
		
		ArrayList<ArrayList<Integer>> list = new ArrayList<ArrayList<Integer>>();
		System.out.println("Enter numbers to put into the array list : ");
		for(int i=0; i < 3; i++) {
			list.add(new ArrayList<Integer>());
		}
		
		for(int i=0; i < 3; i++) {
			for(int j=0; j <= 3; j++) {
				list.get(i).add(s.nextInt());
			}
		}
		System.out.println(list);
		
		s.close();
	}
}
