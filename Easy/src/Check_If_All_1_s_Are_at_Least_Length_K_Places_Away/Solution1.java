package Check_If_All_1_s_Are_at_Least_Length_K_Places_Away;

public class Solution1 {
	public boolean kLengthApart(int[] nums, int k) {
		int n = nums.length;
		int i = -(k + 1);
		int j = 0;

		while (j < n) {
			while (j < n && nums[j] == 0) {
				j++;
				if (j == n) {
					return true;
				}
			}

			int len = j - i;
			if (len <= k) {
				return false;
			}
			i = j;
			j++;
		}

		return true;
	}

	public static void main(String[] args) {
		int[] nums = { 1, 0, 0, 0, 1, 0, 0, 1 };
		int k = 2;

		Solution1 sol1 = new Solution1();
		System.out.println("Output: " + sol1.kLengthApart(nums, k));
	}
}