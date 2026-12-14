package The_Two_Sneaky_Numbers_of_Digitville;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class Solution2 {
	public int[] getSneakyNumbers(int[] nums) {
		int[] res = new int[2];
		int i = 0;
		HashMap<Integer, Integer> map = new HashMap<>();
		for (int ele : nums) {
			map.put(ele, map.getOrDefault(ele, 0) + 1);
		}

		for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
			if (entry.getValue() > 1) {
				res[i++] = entry.getKey();
			}
		}

		return res;
	}

	public static void main(String[] args) {
		int[] nums = { 7, 1, 5, 4, 3, 4, 6, 0, 9, 5, 8, 2 };
		Solution2 sol1 = new Solution2();
		System.out.println("Output: " + Arrays.toString(sol1.getSneakyNumbers(nums)));
	}
}