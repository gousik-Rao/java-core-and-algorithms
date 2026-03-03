package pack.FullStack.BasicAdvance.Collections.Sorting;


import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Sortings {

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter n value: ");
        int n = s.nextInt();

        List<Integer> a = new  ArrayList<>();
        for(int i = 0; i < n ; i++) {
        	a.add(s.nextInt());
        }
        // Write your code here
        int numOfSwaps = 0;
        for(int i = 0; i < n; i++){
            int swap = 0;
            for(int j = 0; j < n - 1; j++){
                if(a.get(j) > a.get(j + 1)){
                	System.out.println(j);
                    int temp = a.get(j);
                    a.set(j, a.get(j + 1));
                    a.set(j + 1, temp);
                    System.out.println(a);
                    numOfSwaps++;
                    swap++;
                }
            }
            if(swap == 0){
                break;
            }
        }
        System.out.println(a);
        System.out.println("Array is sorted in " + numOfSwaps + " swaps.");
        System.out.println("First Element: " + a.get(0));
        System.out.println("Last Element: " + a.get(a.size() - 1));
        s.close();
    }
}
