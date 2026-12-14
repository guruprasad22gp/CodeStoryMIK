package Adjacent_Increasing_Subarrays_Detection_I;

import java.util.List;

public class Solution2 {
	public boolean hasIncreasingSubarrays(List<Integer> nums, int k) {
		int n = nums.size();
		int i = 0;
		int currentRun = 1;
		int prevRun = 0;
		while (i < n) {
			while (i + 1 < n && nums.get(i) < nums.get(i + 1)) {
				i++;
				currentRun++;
			}

			if (currentRun >= 2 * k) {
				return true;
			}

			if (Math.min(currentRun, prevRun) >= k) {
				return true;
			}
			prevRun = currentRun;
			currentRun = 1;
			i++;
		}

		return false;
	}

	public static void main(String[] args) {
		int k = 3;
		List<Integer> nums = List.of(2, 5, 7, 8, 9, 2, 3, 4, 3, 1);

		Solution2 sol1 = new Solution2();
		System.out.println("Output: " + sol1.hasIncreasingSubarrays(nums, k));
	}
}