package Continuous_Subarray_Sum;

import java.util.HashMap;

public class Solution1 {
	public boolean checkSubarraySum(int[] nums, int k) {
		HashMap<Integer, Integer> map = new HashMap<>();
		map.put(0, -1);
		int rem = 0;

		for (int i = 0; i < nums.length; i++) {
			rem = (rem + nums[i]) % k;

			if (map.containsKey(rem)) {
				int j = map.get(rem);
				if (i - j > 1) {
					return true;
				}
			} else {
				map.put(rem, i);
			}
		}

		return false;
	}

	public static void main(String[] args) {
		int[] nums = { 23, 0, 0, 0, 0 };
		int k = 13;

		Solution1 sol1 = new Solution1();
		System.out.println("Output: " + sol1.checkSubarraySum(nums, k));
	}
}