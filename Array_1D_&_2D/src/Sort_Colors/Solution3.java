package Sort_Colors;

import java.util.Arrays;

public class Solution3 {
	public void sortColors(int[] nums) {
		int i = 0;
		int j = 0;
		int k = nums.length - 1;

		while (j <= k) {
			if (nums[j] == 0) {
				int temp = nums[i];
				nums[i] = nums[j];
				nums[j] = temp;
				i++;
				j++;
			} else if (nums[j] == 1) {
				j++;
			} else {
				int temp = nums[j];
				nums[j] = nums[k];
				nums[k] = temp;
				k--;
			}
		}
	}

	public static void main(String[] args) {
		int[] nums = { 2, 0, 2, 1, 1, 0 };

		Solution3 sol1 = new Solution3();
		System.out.println("Before: " + Arrays.toString(nums));
		sol1.sortColors(nums);
		System.out.println("After: " + Arrays.toString(nums));
	}
}