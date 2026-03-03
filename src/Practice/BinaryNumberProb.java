package pack.Practice;

import java.util.Scanner;

public class BinaryNumberProb {
	public static void main(String[] pqrs) {
		Scanner s = new Scanner(System.in);
		System.out.print("Enter a number: ");
		int n = s.nextInt();
        String sBin = Integer.toBinaryString(n);
        int max = Integer.MIN_VALUE;
        int count = 0;
        for (int i = 0; i < sBin.length(); i++) {
			int ch = sBin.charAt(i);
			int a = ch - '0';
			
			if(a == 1) {
				count++;
				max = Math.max(count, max);
			}else {
				count = 0;
			}
		}
        System.out.println(max);
        
        s.close();
		
	}
}
