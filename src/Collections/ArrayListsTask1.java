package pack.FullStack.Advanced.Collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;


public class ArrayListsTask1 {
	Scanner s = new Scanner(System.in);

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		System.out.print("How many values you need to enter: ");
		ArrayListsTask1 alt = new ArrayListsTask1();
		ArrayList<Integer> list = new ArrayList<>();
		int range = s.nextInt();
		for(int i = 0; i < range; i++) {
			list.add(s.nextInt());
		}
//		System.out.print("How many values you need to enter: ");
//		ArrayList<Double> list1 = new ArrayList<>();
//		int range1 = s.nextInt();
//		for(int i = 0; i < range1; i++) {
//			list1.add(s.nextDouble());
//		}
//		System.out.println(alt.one(list));
//		alt.second(list);
//		alt.third(list);
		System.out.println(alt.fourth(list) == true ? "Element is present in the list" : "Element is not present in the list");
//		alt.fifth(list);
//		System.out.println("Average: " + alt.sixth(list1));
		alt.seven(list);
		System.out.println("\nSecond largest element in the list: " + alt.eighth(list));
		
		
		s.close();
	}
//	One
	int one(ArrayList<Integer> list) {
		int sum = 0;
		for(int i = 0; i < list.size(); i++) {
			sum += list.get(i);
		}
		return sum;
	}
//	Two
	void second(ArrayList<Integer> list) {
		System.out.println("Before removing duplicates: " + list);
		ArrayList<Integer> newList = new ArrayList<>();
		for(int i = 0; i < list.size(); i++) {
			if(!newList.contains(list.get(i))) {
				newList.add(list.get(i));
			}
		}
		System.out.println("After removing duplicates: " + newList);
	}
//	Three 
	int third(ArrayList<Integer> list) {
		Collections.sort(list);
		int max = list.getLast();
		int min = list.getFirst();
		System.out.printf("Maximum element: %d%nMinimum Element: %d", max, min);
		return max;
	}
//	Fourth
	boolean fourth(ArrayList<Integer> list) {
		System.out.print("\nEnter an element to check if it is present in the list: ");
		int x = s.nextInt();
		if(list.contains(x)) { return true; }
		return false;
	}
//	Fifth
	void fifth(ArrayList<Integer> list) {
		ArrayList<Integer> list2 = new ArrayList<>();
		list2.addAll(list2);
		System.out.println(list2);
//		list2.add(30);
	}
//	Sixth
	double sixth(ArrayList<Double> list) {
		int sum = 0;
		for(int i = 0; i < list.size(); i++) {
			sum += list.get(i);
		}
		return sum / list.size();
	}
//	Seven
	void seven(ArrayList<Integer> list) {
		Collections.sort(list);
		System.out.println("\nSorted list: " + list);
		Collections.shuffle(list);
		System.out.println("Shuffled list: " + list);
	}
//	Eighth
	int eighth(ArrayList<Integer> list) {
		Collections.sort(list);
		list.removeLast();
		int maximum = list.getLast();
		return maximum;
	}
}

/*

1.program to find the sum of all elements in arraylist
2.program to remove duplicates in arraylist
3.program to find max and min element in arraylist
4.program to check the element is exist or not in arraylist
5.Write a Java program to copy one array list into another.
6.program to find the average of all elements in an arraylist of doubles
7.program to shuffle the arraylist elements
8.program to find second largest element in arraylist

*/