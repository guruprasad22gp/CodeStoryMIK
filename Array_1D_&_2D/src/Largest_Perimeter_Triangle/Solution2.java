package Largest_Perimeter_Triangle;

import java.util.Arrays;

public class Solution2 {
	public int largestPerimeter(int[] nums) {
		Arrays.sort(nums);
		int i = nums.length - 1;
		while (i >= 2) {
			if (nums[i - 1] + nums[i - 2] > nums[i]) {
				return nums[i] + nums[i - 1] + nums[i - 2];
			}
			i--;
		}

		return 0;
	}

	public static void main(String[] args) {
		int[] nums = { 2, 1, 1, 2 };
		Solution2 sol1 = new Solution2();
		System.out.println("Output: " + sol1.largestPerimeter(nums));
	}
}
