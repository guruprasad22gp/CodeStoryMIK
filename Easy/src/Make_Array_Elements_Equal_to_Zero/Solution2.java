package Make_Array_Elements_Equal_to_Zero;

public class Solution2 {
	public int countValidSelections(int[] nums) {
		int sum = 0;
		for (int ele : nums) {
			sum += ele;
		}

		int res = 0;
		int currentSum = 0;
		for (int i = 0; i < nums.length; i++) {
			if (nums[i] == 0) {
				int leftSum = currentSum;
				int rightSum = sum - currentSum;

				if (leftSum == rightSum) {
					res += 2;
				} else if (Math.abs(rightSum - leftSum) <= 1) {
					res += 1;
				}
			}

			currentSum += nums[i];
		}

		return res;
	}

	public static void main(String[] args) {
		int[] nums = { 1, 0, 2, 0, 3 };
		Solution2 sol1 = new Solution2();
		System.out.println("Output: " + sol1.countValidSelections(nums));
	}
}
