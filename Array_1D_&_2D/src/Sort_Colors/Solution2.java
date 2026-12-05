package Sort_Colors;

import java.util.Arrays;

public class Solution2 {
	public void sortColors(int[] nums) {
		int zero = 0;
		int one = 0;
		int two = 0;
		for (int ele : nums) {
			if (ele == 0) {
				zero++;
			} else if (ele == 1) {
				one++;
			} else {
				two++;
			}
		}

		for (int i = 0; i < zero; i++) {
			nums[i] = 0;
		}

		for (int i = zero; i < zero + one; i++) {
			nums[i] = 1;
		}

		for (int i = zero + one; i < zero + one + two; i++) {
			nums[i] = 2;
		}
	}

	public static void main(String[] args) {
		int[] nums = { 2, 0, 2, 1, 1, 0 };

		Solution2 sol1 = new Solution2();
		System.out.println("Before: " + Arrays.toString(nums));
		sol1.sortColors(nums);
		System.out.println("After: " + Arrays.toString(nums));
	}
}