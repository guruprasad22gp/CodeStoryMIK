package Contains_Duplicate_II;

import java.util.HashSet;

public class Solution3 {
	public boolean containsNearbyDuplicate(int[] nums, int k) {
		HashSet<Integer> set = new HashSet<>();
		for (int i = 0; i < nums.length; i++) {
			if (set.contains(nums[i])) {
				return true;
			}
			set.add(nums[i]);

			if (i - k >= 0 && set.contains(nums[i - k])) {
				set.remove(nums[i - k]);
			}

		}

		return false;
	}

	public static void main(String[] args) {
		int[] nums = { 1, 2, 3, 1 };
		int k = 3;

		Solution3 sol1 = new Solution3();
		System.out.println("Output: " + sol1.containsNearbyDuplicate(nums, k));
	}
}