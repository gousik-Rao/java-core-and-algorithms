package pack.Access;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Stack;

@SuppressWarnings("unused")
public class Main {

	public static void main(String[] args) {
//		A obj = new A(10, "Kunal");
        // need to do a few things
        // 1. access the data members
        // 2. modify the data members

//        ArrayList<Integer> list = new ArrayList<>(23);
//        list.DEFAULT_CAPACITY; // We can't access it because it is declared as "private"
//		  This is data hiding
//       
//        int n =  obj.getNum();
//        System.out.println(n);
		
		
		
		Main m = new Main();
		Main.Solution sn = m.new Solution();
		
//		System.out.println(m.reverseEqn("5762"));
//		System.out.println((int)(Math.ceil(Math.log10(10))));
		
//		System.out.println(sn.prime_Sum(10));
		
//		System.out.println(sn.multiplyStrings("11", "-0022"));
		
//		System.out.println(sn.largestPrimeFactor(57599));
//		System.out.println(57742 / 3 == 0);
//		System.out.println(sn.isPrime(28871));
		
//		sn.pattern_M(11);
		
		System.out.println(sn.sockMerchant(7, new ArrayList<>(List.of(1, 2, 1, 2, 1, 3, 2))));
	}
	
	class Solution {
		
		public int sockMerchant(int n, List<Integer> ar) {
		    // Write your code here
			int count = 0;
			
//			Using Hash Set
//			
//			HashSet<Integer> hash = new HashSet<>();
//		    
//			for(int value : ar) {
//				if(hash.contains(value)) {
//					hash.remove(value);
//					count ++;
//				}else
//					hash.add(value);
//			}
			
//			Using Hash Map
			 HashMap<Integer, Integer> hash = new HashMap<>();
			    
			 // Count occurrences of each sock color
			 for (int sock : ar) {
				 hash.put(sock, hash.getOrDefault(sock, 0) + 1);
			 }

			 // Count pairs
			 for (int sockCount : hash.values()) {
				 count += sockCount / 2;  // Each pair is "sockCount / 2"
			 }
			 
			return count;
		}
		
		void pattern_M(int n){
			for(int idx = 1; idx <= n; idx ++) {
				for(int jdx = 1; jdx <= n; jdx++) {
					if(jdx == 1 || jdx == n) {
						System.out.print("* ");
					}
					else if((idx == jdx ) && idx <= n / 2 + 1)
						System.out.print("* ");
					else if(idx + jdx == n + 1 && idx <= n / 2 + 1)
						System.out.print("* ");
					else
						System.out.print("  ");
				}
				System.out.println();
			}
		}
		
		int largestPrimeFactor(int n) {
	        // code here
			
			if(n <= 1)
				return 0;
			
			int maxPrime = -1;
			while(n % 2 == 0) {
				maxPrime = 2;
				n /= 2;
			}
			
			for(int idx = 3; idx <= (int)Math.sqrt(n); idx += 2) {
				while(n % idx == 0) {
					maxPrime = idx;
					n /= idx;
				}
			}
			
			return n > 1 ? n : maxPrime;
			
//			if(n == 0)
//				return 0;
//			
//			boolean[] res = new boolean[n + 1];
//			Arrays.fill(res, true);
//			res[0] = res[1] = false;
//			
//			for(int idx = 2; idx * idx <= n; idx++) {
//				if(res[idx]) {
//					for(int jdx = idx * idx; jdx <= n; jdx += idx) {
//						res[jdx] = false;
//					}
//				}
//			}
//			if(res[n] && n % n ==0)
//				return n;
//			
//	        int maxPrime = 0;
//	        for(int idx = 2; idx <= n / 2; idx++){
//	            if(res[idx]) {
//	            	if(n % idx == 0 && idx > maxPrime) {
//	            		maxPrime = idx;
//	            	}
//	            }
//	        }
//	        System.out.println(Arrays.toString(res));
//	        return maxPrime;
	    }
		
		private boolean isPrime(int n){
//			Sieve Eratosthenes methpd
//			boolean[] res = new boolean[n + 1];
//			Arrays.fill(res, true);
//			res[0] = res[1] = false;
//			
//			for(int idx = 2; idx * idx <= n; idx++) {
//				if(res[idx]) {
//					for(int jdx = idx * idx; jdx <= n; jdx++) {
//						res[jdx] = false;
//					}
//				}
//			}
			
	        for(int idx = 2; idx <= (int)Math.sqrt(n); idx++){
	            if(n % idx == 0){
	                return false;
	            }
	        }
	        return true;
	    }
		
		public String multiplyStrings(String s1,String s2){

//			Checking if having negative sign
			boolean isNegative = false;
			if(s1.charAt(0) == '-' && s2.charAt(0) != '-') isNegative = true;
			if(s2.charAt(0) == '-' && s1.charAt(0) != '-') isNegative = true;
			
//			Removing leading zeros
	        s1 = s1.replaceFirst("^0+", "");
	        s2 = s2.replaceFirst("^0+", "");
	        
	        if(s1.isEmpty() || s2.isEmpty()) return "0"; // If any of the string's length is 0 after removing leading zeros return '0';                     
	        
	        if(s1.charAt(0) == '-') s1 = s1.substring(1);
	        if(s2.charAt(0) == '-') s2 = s2.substring(1);
	        
	        int min = s1.length();
	        int max = s2.length();
	        
	        int[] prod = new int[min + max];
	        
//	        Doing the digits multiplication and storing the result in the array from reverse
	        for(int idx = min - 1; idx >= 0; idx--){
	            for(int jdx = max - 1; jdx >= 0; jdx--){
	                int carry = prod[idx + jdx + 1];
	                
	                int product = (s1.charAt(idx) - '0') * (s2.charAt(jdx) - '0') + carry ;
	                
	                int pos1 = idx + jdx;
	                int pos2 = idx + jdx + 1;
	                
	                prod[pos2] = product % 10;
	                prod[pos1] += product / 10; // Handle overflow carry correctly

	                
	            }
	        }
	        
//	        Converting the array to string
	        boolean zero = true;
	        StringBuilder sb = new StringBuilder();
	        for(int idx = 0; idx < prod.length; idx++){
//	        	Skipping leading zeros if any in the array
	            if(prod[idx] == 0 && zero){
	                continue;
	            }
	            zero = false;
	            
	            sb.append(prod[idx]);
	        }
	        
//	        Inserting - sign if it has any
	        if(isNegative) sb.insert(0, '-');
	        
	        System.out.println(Arrays.toString(prod));
	        return sb.length() == 0 ? "0" : sb.toString();
	    }
		
		public int prime_Sum(int n) {
			boolean[] res = new boolean[n + 1];
			Arrays.fill(res, true);
			
			res[0] = res[1] = false;
			
			for(int idx = 2; idx * idx <= n; idx++) {
				if(res[idx]) {
					for(int jdx = idx * idx; jdx <= n; jdx += idx) {
						res[jdx] = false;
					}
				}
			}
			int sum = 0;
			for(int idx = 2; idx <= n; idx++) {
				if(res[idx])
					sum += idx;
			}
			return sum;
		}
		
	    
	    public int addDigits(int num) {
	    	if(num < 10)
	    		return num;
	    	if(num == 0)
	    		return 0;
	    	
	    	int sum = sum(num);
	    	return addDigits(sum);
	    }
	    private int sum(int num) {
	    	int sum = 0;
	    	while(num > 0) {
	    		int temp = num % 10;
	    		sum += temp;
	    		num /= 10;
	    	}
	    	return sum;
	    }
	    
	    String reverseEqn(String S){
	        // your code here
	        Stack<String> number = new Stack<>();
	        Stack<Character> chr = new Stack<>();
	        StringBuilder result = new StringBuilder();
	        int count = 0;
	        for(int idx = 0; idx < S.length(); idx++){
	            if(idx == S.length() - 1){
	                number.push(S.substring(count, S.length()));
	            }
	            if(S.charAt(idx) == '-' || S.charAt(idx) == '+' || S.charAt(idx) == '*' || S.charAt(idx) == '/'){
	                number.push(S.substring(count, idx));
	                chr.push(S.charAt(idx));
	                count = idx + 1;
	            }
	        }
	        System.out.println(number);
	        System.out.println(chr);
	        
	        while(!number.isEmpty()) {
	        	result.append(number.pop());
	        	if(!chr.isEmpty()) {
	        		result.append(chr.pop());
	        	}
	        }
	        return result.toString();
	    }
	}
	
	

}









