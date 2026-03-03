package pack.FullStack.BasicAdvance.Collections.Lists;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Task1 {
	Scanner s = new Scanner(System.in);

	public static void main(String[] oipo) {
		Task1 t = new Task1();
		
		System.out.println("Task 1: " + t.one());
		t.two(t.one());
		t.three(t.one());
		t.four(t.one());
		t.six(t.one());
		t.eight(t.one());
		t.nine(t.one());
		t.ten(t.one());
		t.eleven(t.one());
		t.twelve(t.one());
		
		System.out.println(t.five(t.one()));
		t.seven(t.one());
	}
	
	ArrayList<String> one() {
		ArrayList<String> colors = new ArrayList<>();
		String[] color = {"Red", "Blue", "Green", "Black", "Neon"};
		for(String ch : color) {
			colors.add(ch);
		}
		return colors;
	}
	
	void two(ArrayList<String> elements) {
		System.out.println("\nTask 2: ");
		for (int i = 0; i < elements.size(); i++) {
			System.out.print(elements.get(i) + " ");
		}
		System.out.println();
	}
	
	void three(ArrayList<String> firstElem) {
		System.out.println("\nTask 3: ");

		System.out.println(firstElem);
		firstElem.addFirst("Royal Blue");
		System.out.println(firstElem);
	}
	
	void four(ArrayList<String> indexElem) {
		System.out.println("\nTask 4: ");
		System.out.println(indexElem.get(3));
	}
	
	ArrayList<String> five(ArrayList<String> updateElem) {
		System.out.println("\nTask 5: ");
		System.out.print("Enter an color name to replace: ");
		String replace = s.nextLine();
		if(!updateElem.contains(replace)) {
			System.out.println(replace + " doesn't exists in the list");
			return updateElem;
		}
		System.out.print("Enter an new color name to add: ");
		String newValue = s.nextLine();
		
		for(int i = 0; i < updateElem.size(); i++) {
			if(!updateElem.get(i).equalsIgnoreCase(replace)) {
				updateElem.remove(replace);
				updateElem.add(newValue);
				break;
			}else {
				
			}
		}
		return updateElem;
	}
	
	void six(ArrayList<String> updateElem) {
		System.out.println("\nTask 6: ");
		System.out.println("Before: " + updateElem);
		updateElem.remove(2);
		System.out.println("After: " + updateElem);
	}
	
	void seven(ArrayList<String> searchElem) {
		System.out.println("\nTask 7: ");
		System.out.print("Enter an element to search in the List: ");
		String search = s.nextLine();
		if(searchElem.contains(search)) {
			System.out.println("Element is present in the list");
		}else {
			System.out.println("Element is not in the list");
		}
	}
	
	void eight(ArrayList<String> sortList) {
		System.out.println("\nTask 8: ");
		System.out.println("Before: " + sortList);
		Collections.sort(sortList);
		System.out.println("After: " +  sortList);
	}
	
	void nine(ArrayList<String> orgList) {
		ArrayList<String> copyList = new ArrayList<String>();
		System.out.println("\nTask 9: ");
		System.out.println("Before copying: " + copyList);
//		Collections.copy(copyList, orgList);
//		System.out.println("After copying: " + copyList);
	}
	
	void ten(ArrayList<String> shuffleList) {
		System.out.println("\nTask 10: ");
		System.out.println("Before: " + shuffleList);
		Collections.shuffle(shuffleList); // Shuffles the list each tim when we call the method
		System.out.println("After: " + shuffleList);
	}
	
	void eleven(ArrayList<String> reverseList) {
		System.out.println("\nTask 11: ");
		System.out.println("Before: " + reverseList);
		Collections.reverse(reverseList);
		System.out.println("After: " + reverseList);
	}
	
	void twelve(ArrayList<String> subList) {
		System.out.println("\nTask 12: ");
		System.out.println(subList.subList(0, 3));
	}
}

/*
1. Write a Java program to create an array list, add some colors (strings) and print out the collection.
2. Write a Java program to iterate through all elements in an array list.
3. ⁠Write a Java program to insert an element into the array list at the first position
4. ⁠Write a Java program to retrieve an element (at a specified index) from a given array list.
5. ⁠Write a Java program to update an array element by the given element.
6. ⁠Write a Java program to remove the third element from an array list.
7. ⁠Write a Java program to search for an element in an array list.
8. ⁠Write a Java program to sort a given array list
9. ⁠Write a Java program to copy one array list into another.
10. ⁠Write a Java program to shuffle elements in an array list.
11. ⁠Write a Java program to reverse elements in an array list.
12. ⁠Write a Java program to extract a portion of an array list.
*/




























