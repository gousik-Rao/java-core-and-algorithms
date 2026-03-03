package KunalAssignment;

import java.util.Arrays;
import java.util.Scanner;

public class SieveMethod {

	
	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		SieveMethod sm = new SieveMethod();
		
		System.out.print("Enter Testcases: ");
		int t  = s.nextInt();
		boolean[] res = sm.sieve((int)Math.pow(10, 6));
		
		for(int idx = 0; idx < t; idx ++) {
			if(res[s.nextInt()]) {
				System.out.println("Yes");
			}else {
				System.out.println("No");
			}
		}
		
		s.close();
	}
	
	boolean[] sieve(int n) {
		boolean[] res = new boolean[n + 1];
		Arrays.fill(res, true);
		res[0] = false; res[1] = false;
		
		for(int idx = 2; idx * idx <= n; idx++) {
			if(res[idx]) {
				for(int jdx = idx * idx; jdx <= n; jdx += idx) {
					res[jdx] = false;
				}
			}
		}
		return res;
	}
}
