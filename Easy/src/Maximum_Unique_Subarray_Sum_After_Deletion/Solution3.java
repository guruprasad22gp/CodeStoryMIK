package Maximum_Unique_Subarray_Sum_After_Deletion;

public class Solution3 {
	public int maxSum(int[] nums) {
		int minEle = Integer.MIN_VALUE;
		int[] arr = new int[101];
		for (int ele : nums) {
			if (ele > 0) {
				arr[ele] = 1;
			}

			minEle = Math.max(ele, minEle);
		}

		if (minEle < 0) {
			return minEle;
		}

		int sum = 0;
		for (int i = 0; i < 101; i++) {
			if (arr[i] == 1) {
				sum += i;
			}
		}
		return sum;
	}

	public static void main(String[] args) {
		int[] nums = { 1, 1, 0, 1, 1 };
		Solution3 sol1 = new Solution3();
		System.out.println("Output: " + sol1.maxSum(nums));
	}
}