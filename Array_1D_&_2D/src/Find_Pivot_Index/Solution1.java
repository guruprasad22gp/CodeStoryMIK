package Find_Pivot_Index;

public class Solution1 {
	public int pivotIndex(int[] nums) {
		int n = nums.length;
		int[] prefixSum = new int[n];
		prefixSum[0] = nums[0];

		for (int i = 1; i < n; i++) {
			prefixSum[i] = nums[i] + prefixSum[i - 1];
		}

		int sum = prefixSum[n - 1];

		for (int i = 0; i < n; i++) {
			int leftSum = prefixSum[i] - nums[i];
			int rightSum = sum - prefixSum[i];

			if (leftSum == rightSum) {
				return i;
			}
		}

		return -1;
	}

	public static void main(String[] args) {
		int[] nums = { 2, 1, -1 };
		Solution1 sol1 = new Solution1();
		System.out.println("Output: " + sol1.pivotIndex(nums));
	}
}
