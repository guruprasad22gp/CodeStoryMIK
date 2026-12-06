package Sum_of_Even_Numbers_After_Queries;

import java.util.Arrays;

public class Solution2 {
	public int[] sumEvenAfterQueries(int[] nums, int[][] queries) {
		int[] res = new int[queries.length];
		int j = 0;
		for (int[] x : queries) {
			int index = x[1];
			int val = x[0];
			nums[index] += val;
			int sum = 0;
			for (int ele : nums) {
				sum += ele % 2 == 0 ? ele : 0;
			}

			res[j++] = sum;
		}

		return res;
	}

	public static void main(String[] args) {
		int[] nums = { 1, 2, 3, 4 };
		int[][] queries = { { 1, 0 }, { -3, 1 }, { -4, 0 }, { 2, 3 } };

		Solution2 sol1 = new Solution2();
		System.out.println("Output: " + Arrays.toString(sol1.sumEvenAfterQueries(nums, queries)));
	}
}