package pack.FullStack.BasicAdvance.Collections.Sorting;

import java.util.Scanner;

class Printer <T> { // <P> usage of generics understand it properly please
//	By convention
/*
	T: Typically used to represent a generic type (like in Printer<T>).
	E: Used for elements in a collection (e.g., List<E>).
	K and V: Used to represent key and value in a map (e.g., Map<K, V>).
	N: Used to represent a number.
 */

    /**
    *    Method Name: printArray
    *    Print each element of the generic array on a new line. Do not return anything.
    *    @param A generic array
    **/
    
    // Write your code here
    void printArray(T[] array){
        for(T ar : array){
            System.out.print(ar + " ");
        }
    }
}

public class Generics {
    
    public static void main(String args[]){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Integer Array Size: ");
        int n = scanner.nextInt();
        Integer[] intArray = new Integer[n];
        for (int i = 0; i < n; i++) {
            intArray[i] = scanner.nextInt();
        }

        System.out.print("String Array Size: ");
        n = scanner.nextInt();
        String[] stringArray = new String[n];
        for (int i = 0; i < n; i++) {
            stringArray[i] = scanner.next();
        }
        
        Printer<Integer> intPrinter = new Printer<Integer>();
        Printer<String> stringPrinter = new Printer<String>();
        intPrinter.printArray( intArray  );
        stringPrinter.printArray( stringArray );
        if(Printer.class.getDeclaredMethods().length > 1){
            System.out.println("The Printer class should only have 1 method named printArray.");
        }
    scanner.close();
    } 
}
