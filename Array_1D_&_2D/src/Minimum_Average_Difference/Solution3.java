package Minimum_Average_Difference;

public class Solution3 {
	public int minimumAverageDifference(int[] nums) {
		int n = nums.length;
		long[] prefixSum = new long[n];
		prefixSum[0] = nums[0];
		for (int i = 1; i < n; i++) {
			prefixSum[i] = prefixSum[i - 1] + nums[i];
		}

		int index = -1;
		long minAvg = Long.MAX_VALUE;

		for (int i = 0; i < n; i++) {
			long leftSum = prefixSum[i];
			long rightSum = prefixSum[n - 1] - prefixSum[i];
			long leftAvg = leftSum / (i + 1);
			long rightAvg = n - i - 1 == 0 ? 0 : rightSum / (n - i - 1);

			long avgDiff = Math.abs(rightAvg - leftAvg);
			if (avgDiff < minAvg) {
				minAvg = avgDiff;
				index = i;
			}
		}

		return index;
	}

	public static void main(String[] args) {
		int[] nums = { 2, 5, 3, 9, 5, 3 };
		Solution3 sol1 = new Solution3();
		System.out.println("Output: " + sol1.minimumAverageDifference(nums));
	}
}