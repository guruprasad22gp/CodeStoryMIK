package Count_Hills_and_Valleys_in_an_Array;

public class Solution1 {
	public int countHillValley(int[] nums) {
		int count = 0;
		int i = 0;
		int j = 1;

		while (j + 1 < nums.length) {
			if ((nums[i] < nums[j] && nums[j] > nums[j + 1]) || (nums[i] > nums[j] && nums[j] < nums[j + 1])) {
				count++;
				i = j;
			}
			j++;
		}
		return count;
	}

	public static void main(String[] args) {
		int[] nums = { 2, 4, 1, 1, 6, 5 };
		Solution1 sol1 = new Solution1();
		System.out.println("Output: " + sol1.countHillValley(nums));
	}
}