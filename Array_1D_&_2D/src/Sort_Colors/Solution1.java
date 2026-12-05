package Sort_Colors;

import java.util.Arrays;

public class Solution1 {
	public void sortColors(int[] nums) {
		Arrays.sort(nums);
	}

	public static void main(String[] args) {
		int[] nums = { 2, 0, 2, 1, 1, 0 };

		Solution1 sol1 = new Solution1();
		System.out.println("Before: " + Arrays.toString(nums));
		sol1.sortColors(nums);
		System.out.println("After: " + Arrays.toString(nums));
	}
}