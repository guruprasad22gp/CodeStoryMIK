package Set_Mismatch;

import java.util.Arrays;

public class Solution3 {
	public int[] findErrorNums(int[] nums) {
		int[] res = new int[2];

		for (int i = 0; i < nums.length; i++) {
			if (nums[Math.abs(nums[i]) - 1] < 0) {
				res[0] = Math.abs(nums[i]);
			} else {
				nums[Math.abs(nums[i]) - 1] *= -1;
			}
		}

		for (int i = 0; i < nums.length; i++) {
			if (nums[i] > 0) {
				res[1] = i + 1;
			}
		}

		return res;
	}

	public static void main(String[] args) {
		int[] nums = { 1, 2, 2, 4 };

		Solution3 sol1 = new Solution3();
		System.out.println("Output: " + Arrays.toString(sol1.findErrorNums(nums)));
	}
}