package Find_Original_Array_From_Doubled_Array;

import java.util.Arrays;
import java.util.HashMap;

public class Solution1 {
	public int[] findOriginalArray(int[] changed) {
		int n = changed.length;
		if (n % 2 == 1) {
			return new int[] {};
		}

		HashMap<Integer, Integer> map = new HashMap<>();
		for (int ele : changed) {
			map.put(ele, map.getOrDefault(ele, 0) + 1);
		}

		int[] res = new int[n / 2];
		int j = 0;
		Arrays.sort(changed);
		for (int ele : changed) {
			int twice = ele * 2;
			if (!map.containsKey(ele)) {
				continue;
			}

			map.put(ele, map.getOrDefault(ele, 0) - 1);
			if (map.get(ele) == 0) {
				map.remove(ele);
			}

			if (!map.containsKey(twice)) {
				return new int[] {};
			}

			res[j++] = ele;
			map.put(twice, map.getOrDefault(twice, 0) - 1);

			if (map.containsKey(twice) && map.get(twice) == 0) {
				map.remove(twice);
			}
		}

		return res;
	}

	public static void main(String[] args) {
		int[] changed = { 6, 3, 0, 1 };
		Solution1 sol1 = new Solution1();
		System.out.println("Output: " + Arrays.toString(sol1.findOriginalArray(changed)));
	}
}