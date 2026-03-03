package pack.StaticExample;

import java.util.Arrays;

public class SortedSquares {

	public static void main(String[] args) {
		int[] nums = {-4, -1, 0, 3, 10};
		nums = sortedSquares(nums);
		
		System.out.println(Arrays.toString(nums));
	}
	
	static int[] sortedSquares(int[] nums) {
		for(int idx = 0; idx < nums.length; idx++) {
			nums[idx] = (int)Math.pow(nums[idx], 2);
		}
		
		Arrays.sort(nums);
		
		return nums;
	}
}
