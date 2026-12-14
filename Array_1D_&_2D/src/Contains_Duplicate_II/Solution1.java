package Contains_Duplicate_II;

public class Solution1 {
	public boolean containsNearbyDuplicate(int[] nums, int k) {
		int n = nums.length;
		for (int i = 0; i < n; i++) {
			for (int j = i + 1; j <= Math.min(i + k, n - 1); j++) {
				if (nums[i] == nums[j]) {
					return true;
				}
			}
		}

		return false;
	}

	public static void main(String[] args) {
		int[] nums = { 1, 2, 3, 1 };
		int k = 3;

		Solution1 sol1 = new Solution1();
		System.out.println("Output: " + sol1.containsNearbyDuplicate(nums, k));
	}
}