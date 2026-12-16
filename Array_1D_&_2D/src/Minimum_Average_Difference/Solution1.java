package Minimum_Average_Difference;

public class Solution1 {
	public int minimumAverageDifference(int[] nums) {
		int n = nums.length;
		long minAvg = Long.MAX_VALUE;
		int index = -1;
		long leftSum = 0;
		for (int i = 0; i < n; i++) {
			leftSum += nums[i];
			long rightSum = 0;
			for (int j = i + 1; j < n; j++) {
				rightSum += nums[j];
			}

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
		int[] nums = { 0 };
		Solution1 sol1 = new Solution1();
		System.out.println("Output: " + sol1.minimumAverageDifference(nums));
	}
}