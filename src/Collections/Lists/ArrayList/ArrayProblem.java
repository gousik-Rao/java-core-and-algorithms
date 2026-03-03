package pack.Collections.ArrayList;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class ArrayProblem {

	public static void main(String[] args) {
		ArrayProblem ap = new ArrayProblem();
//		System.out.println(ap.one(Arrays.asList(1000000001l, 1000000002l, 1000000003l, 1000000004l, 1000000005l)));
		
		int[]b = {11 ,3 ,7 ,1, 7}; int a[] = {11, 7, 1, 13, 21, 3, 7, 3};
		System.out.println(ap.isSubset(a, b));
	}
	
	Long one(List<Long> ar) {
		System.out.println(ar.size());
		long sum = 0;
		for(int idx = 0; idx < ar.size(); idx++){
	        sum += ar.get(idx);
	    }
	    return sum;
    }
	
	public Map<Integer, Integer> getMinMax(int[] arr) {
        // Code Here
        int min = Arrays.stream(arr).min().orElse(0);
        int max = Arrays.stream(arr).max().orElse(0);
        
        return new HashMap<>(min, max);
    }
	
	public boolean isSubset(int a[], int[] b) {
//		List<Integer> listOne = Arrays.stream(b)
//										.boxed()
//										.collect(Collectors.toList());
//		List<Integer> listTwo = Arrays.stream(a)
//										.boxed()
//										.collect(Collectors.toList());
//		
//		boolean result = true;
//		for(int one : listOne) {
//			if(listTwo.contains(one)){
//				continue;
//			}
//			else{
//			    return false;
//			}
//		}
		
		/* --> Alternate way for versions below Java 8 */
		Set<Integer> listOne = new HashSet<>();
		Set<Integer> listTwo = new HashSet<>();
		
		for(int idx = 0; idx < a.length; idx++){
		    listTwo.add(a[idx]);
		}
		for(int idx = 0; idx < b.length; idx++){
		    listOne.add(b[idx]);
		}
		
//		boolean result = true;
		
//		for(int one : listOne) {
//			if(listTwo.contains(one)){
//				continue;
//			}
//			else{
//			    return false;
//			}
//		}
		
		if(listTwo.containsAll(listOne)) {
			return true;
		}
		
/*		 */
		
		return false;
	}
}












