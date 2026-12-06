package Sum_of_Even_Numbers_After_Queries;

import java.util.Arrays;

public class Solution1 {
	public int[] sumEvenAfterQueries(int[] nums, int[][] queries) {
		int sum = 0;
		for (int ele : nums) {
			if (ele % 2 == 0) {
				sum += ele;
			}
		}
		int j = 0;
		int[] res = new int[queries.length];
		for (int[] x : queries) {
			int index = x[1];
			int ele = nums[index] + x[0];

			if (ele % 2 == 0) {
				sum += ele;
			}

			if (nums[index] % 2 == 0) {
				sum -= nums[index];
			}

			res[j++] = sum;
			nums[index] = ele;
		}

		return res;
	}

	public static void main(String[] args) {
		int[] nums = { 1, 2, 3, 4 };
		int[][] queries = { { 1, 0 }, { -3, 1 }, { -4, 0 }, { 2, 3 } };

		Solution1 sol1 = new Solution1();
		System.out.println("Output: " + Arrays.toString(sol1.sumEvenAfterQueries(nums, queries)));
	}
}