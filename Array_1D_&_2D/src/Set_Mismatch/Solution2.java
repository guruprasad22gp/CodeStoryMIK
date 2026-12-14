package Set_Mismatch;

import java.util.Arrays;

public class Solution2 {
	public int[] findErrorNums(int[] nums) {
		int n = nums.length;
		int[] freq = new int[n];
		for (int ele : nums) {
			freq[ele - 1]++;
		}
		int[] res = new int[2];
		for (int i = 1; i <= n; i++) {
			if (freq[i - 1] == 0) {
				res[1] = i;
			}

			if (freq[i - 1] == 2) {
				res[0] = i;
			}
		}

		return res;
	}

	public static void main(String[] args) {
		int[] nums = { 1, 2, 2, 4 };

		Solution2 sol1 = new Solution2();
		System.out.println("Output: " + Arrays.toString(sol1.findErrorNums(nums)));
	}
}