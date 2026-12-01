package Maximum_Unique_Subarray_Sum_After_Deletion;

import java.util.TreeSet;

public class Solution2 {
	public int maxSum(int[] nums) {
		int min = Integer.MIN_VALUE;
		TreeSet<Integer> set = new TreeSet<>();
		for (int ele : nums) {
			min = Math.max(ele, min);
			if (ele > 0) {
				set.add(ele);
			}
		}

		if (min < 0) {
			return min;
		}

		int sum = 0;
		for (int ele : set) {
			sum += ele;
		}

		return sum;
	}

	public static void main(String[] args) {
		int[] nums = { 1, 1, 0, 1, 1 };
		Solution2 sol1 = new Solution2();
		System.out.println("Output: " + sol1.maxSum(nums));
	}
}