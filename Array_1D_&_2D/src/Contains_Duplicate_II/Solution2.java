package Contains_Duplicate_II;

import java.util.HashMap;

public class Solution2 {
	public boolean containsNearbyDuplicate(int[] nums, int k) {
		HashMap<Integer, Integer> map = new HashMap<>();
		for (int i = 0; i < nums.length; i++) {
			if (map.containsKey(nums[i])) {
				int j = map.get(nums[i]);
				if (i - j <= k) {
					return true;
				}
			}
			map.put(nums[i], i);
		}

		return false;
	}

	public static void main(String[] args) {
		int[] nums = { 1, 2, 3, 1 };
		int k = 3;

		Solution2 sol1 = new Solution2();
		System.out.println("Output: " + sol1.containsNearbyDuplicate(nums, k));
	}
}