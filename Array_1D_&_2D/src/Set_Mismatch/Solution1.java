package Set_Mismatch;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class Solution1 {
	public int[] findErrorNums(int[] nums) {
		HashMap<Integer, Integer> map = new HashMap<>();
		for (int ele : nums) {
			map.put(ele, map.getOrDefault(ele, 0) + 1);
		}
		int[] res = new int[2];
		int sum = 0;
		for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
			sum += entry.getKey();
			if (entry.getValue() > 1) {
				res[0] = entry.getKey();
			}
		}
		int n = nums.length;
		res[1] = (n * (n + 1) / 2) - sum;
		return res;
	}

	public static void main(String[] args) {
		int[] nums = { 1, 2, 2, 4 };

		Solution1 sol1 = new Solution1();
		System.out.println("Output: " + Arrays.toString(sol1.findErrorNums(nums)));
	}
}