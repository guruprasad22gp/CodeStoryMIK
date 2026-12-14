package Largest_Perimeter_Triangle;

public class Solution1 {
	public int largestPerimeter(int[] nums) {
		int max = 0;
		int n = nums.length;
		for (int i = 0; i < n - 2; i++) {
			for (int j = i + 1; j < n - 1; j++) {
				for (int k = j + 1; k < n; k++) {
					if (nums[i] + nums[j] > nums[k] && nums[i] + nums[k] > nums[j] && nums[j] + nums[k] > nums[i]) {
						max = Math.max(max, nums[i] + nums[j] + nums[k]);
					}
				}
			}
		}

		return max;
	}

	public static void main(String[] args) {
		int[] nums = { 2, 1, 1 };
		Solution1 sol1 = new Solution1();
		System.out.println("Output: " + sol1.largestPerimeter(nums));
	}
}
