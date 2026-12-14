package The_Two_Sneaky_Numbers_of_Digitville;

import java.util.Arrays;
import java.util.HashSet;

public class Solution1 {
	public int[] getSneakyNumbers(int[] nums) {
		int[] res = new int[2];
		int i = 0;
		HashSet<Integer> set = new HashSet<>();
		for (int ele : nums) {
			if (set.contains(ele)) {
				res[i++] = ele;
			}
			set.add(ele);
		}

		return res;
	}

	public static void main(String[] args) {
		int[] nums = { 7, 1, 5, 4, 3, 4, 6, 0, 9, 5, 8, 2 };
		Solution1 sol1 = new Solution1();
		System.out.println("Output: " + Arrays.toString(sol1.getSneakyNumbers(nums)));
	}
}