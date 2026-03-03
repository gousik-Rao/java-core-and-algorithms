package pack.FullStack.BasicProblems;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class ArrayProblems {
	public static void main(String[] pqrs) {
		Scanner s = new Scanner(System.in);
		System.out.println("Enter numbers: ");
		int[] arr = new int[5];
		for(int i = 0; i < 5; i++) {
			arr[i] = s.nextInt();
		}
		System.out.println(Arrays.toString(arr));
		ArrayProblems ap = new ArrayProblems();
		
		System.out.print("Sum of elements in the array: ");
		System.out.println(ap.probOne(arr));
		ap.probTwo(arr);
		ap.probThree(arr);
		ap.countOfValue(arr);
		
		s.close();
	}
	
	public int probOne(int[] arr) {
		int sum = 0;
		for(int i = 0; i < arr.length; i++) {
			sum += arr[i];
		}
		return sum;
	}
	
	public void probTwo(int[] arr) {
		for (int i = 0; i < arr.length - 1; i++) {
			for(int j = 0; j < arr.length - 1 - i; j++) {
				if(arr[j] > arr[j + 1]) {
					int temp = arr[j];
					arr[j] = arr[j + 1];
					arr[j + 1] = temp;
				}
			}
		}
		System.out.println(Arrays.toString(arr));
	}
	
	public void probThree(int[] arr) {
		int max = arr[0], min = arr[0];
		for(int out = 0; out < arr.length; out++) {
			for(int inn = out + 1; inn < arr.length - 1; inn++) {
				if(max < arr[inn]) {
					max = arr[inn];
				}
				if(min > arr[inn]) {
					min = arr[inn];
				}
			}
		}
		if(arr[arr.length - 1] > max)
			max = arr[arr.length - 1];
		System.out.println("Max: " + max + "\nMin: " + min + "\n");
	}
	
	public void countOfValue(int[] arr) {
		boolean[] visited = new boolean[arr.length];
		Arrays.fill(visited, false);
		for (int i = 0; i < arr.length; i++) {
			int count = 0;
			if(visited[i] == true) {
				continue;
			}else {
				for (int j = 0; j < arr.length; j++) {
					if(arr[i] == arr[j]) {
						count++;
						visited[j] = true;
					}
				}
			}
			System.out.println(arr[i] + " -- " + count);
		}
		frequencyUsingMap(arr);
	}
//	Using a hash map, we can print the frequency of the elements in the array
	void frequencyUsingMap(int[] arr){
		System.out.println("\nUsing Map");
		Map<Integer, Integer> freq = new HashMap<>();
		for (int i = 0; i < arr.length; i++) {
			if(freq.containsKey(arr[i])) {
				freq.put(arr[i], freq.get(arr[i]) + 1);
			}else {
				freq.put(arr[i], 1);
			}
		}
		
		for(Map.Entry<Integer, Integer> entry: freq.entrySet()) {
			System.out.println(entry.getKey() + " -- "+ entry.getValue());
		}
	}
}


/*
 * TASK

   1.SUM OF ARRAY ->int A[]={3,2,1}; =6
   2.SORT THE ARRAY ->int a[]={4,1,5,3,2}
      output: 1 2 3 4 5
   3.FIND THE MIN AND MAX VALUE
      int a[]={3,2,1,5,7,0,8};
	  min:0
	  max:8
    4.COUNT OF EACH VALUE
	  int a[]={2,4,1,2,1,5};
	  2-2
	  4-1
	  1-2
	  5-1
 */