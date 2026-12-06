package Find_Pivot_Index;

public class Solution3 {
	public int pivotIndex(int[] nums) {
		int n = nums.length;
		int sum = 0;
		for (int ele : nums) {
			sum += ele;
		}

		int currSum = 0;
		for (int i = 0; i < n; i++) {
			int leftSum = currSum;
			currSum += nums[i];
			int rightSum = sum - currSum;
			if (leftSum == rightSum) {
				return i;
			}
		}
		return -1;
	}

	public static void main(String[] args) {
		int[] nums = { 2, 1, -1 };
		Solution3 sol1 = new Solution3();
		System.out.println("Output: " + sol1.pivotIndex(nums));
	}
}
