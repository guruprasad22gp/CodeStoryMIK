package Minimum_Average_Difference;

public class Solution4 {
	public int minimumAverageDifference(int[] nums) {
		int n = nums.length;
		long sum = 0;
		for (int ele : nums) {
			sum += ele;
		}

		int index = -1;
		long minAvg = Long.MAX_VALUE;
		long leftSum = 0;
		for (int i = 0; i < n; i++) {
			leftSum = nums[i];
			long rightSum = sum - leftSum;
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
		Solution4 sol1 = new Solution4();
		System.out.println("Output: " + sol1.minimumAverageDifference(nums));
	}
}