package Increasing_Triplet_Subsequence;

public class Solution2 {
	public boolean increasingTriplet(int[] nums) {
		int num1 = Integer.MAX_VALUE;
		int num2 = Integer.MAX_VALUE;

		for (int ele : nums) {
			if (ele <= num1) {
				num1 = ele;
			} else if (ele <= num2) {
				num2 = ele;
			} else {
				return true;
			}
		}

		return false;
	}

	public static void main(String[] args) {
		int[] nums = { 6, 5, 2, 4, 3 };
		Solution2 sol1 = new Solution2();
		System.out.println("Output: " + sol1.increasingTriplet(nums));
	}
}