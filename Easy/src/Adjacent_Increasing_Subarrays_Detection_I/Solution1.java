package Adjacent_Increasing_Subarrays_Detection_I;

import java.util.List;

public class Solution1 {
	public boolean hasIncreasingSubarrays(List<Integer> nums, int k) {
		int n = nums.size();

		for (int i = 0; i <= n - 2 * k; i++) {
			if (check(nums, i, i + k - 1) && check(nums, i + k, i + 2 * k - 1)) {
				return true;
			}
		}

		return false;
	}

	private boolean check(List<Integer> arr, int start, int end) {
		for (int i = start; i < end; i++) {
			if (arr.get(i) >= arr.get(i + 1)) {
				return false;
			}
		}

		return true;
	}

	public static void main(String[] args) {
		int k = 5;
		List<Integer> nums = List.of(1, 2, 3, 4, 4, 4, 4, 5, 6, 7);

		Solution1 sol1 = new Solution1();
		System.out.println("Output: " + sol1.hasIncreasingSubarrays(nums, k));
	}
}