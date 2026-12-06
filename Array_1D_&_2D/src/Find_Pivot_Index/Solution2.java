package Find_Pivot_Index;

public class Solution2 {
	public int pivotIndex(int[] nums) {
		int n = nums.length;
		int[] prefixSum = new int[n];
		prefixSum[0] = nums[0];

		for (int i = 1; i < n; i++) {
			prefixSum[i] = nums[i] + prefixSum[i - 1];
		}

		int[] suffixSum = new int[n];
		suffixSum[n - 1] = nums[n - 1];
		for (int i = n - 2; i >= 0; i--) {
			suffixSum[i] = suffixSum[i + 1] + nums[i];
		}

		for (int i = 0; i < n; i++) {
			if (prefixSum[i] == suffixSum[i]) {
				return i;
			}
		}

		return -1;
	}

	public static void main(String[] args) {
		int[] nums = { 2, 1, -1 };
		Solution2 sol1 = new Solution2();
		System.out.println("Output: " + sol1.pivotIndex(nums));
	}
}
