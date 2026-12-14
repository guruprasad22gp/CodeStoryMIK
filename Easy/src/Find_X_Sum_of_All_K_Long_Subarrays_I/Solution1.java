package Find_X_Sum_of_All_K_Long_Subarrays_I;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

public class Solution1 {
	public int[] findXSum(int[] nums, int k, int x) {
		int n = nums.length;
		int i = 0;
		int j = 0;
		int[] res = new int[n - k + 1];
		HashMap<Integer, Integer> map = new HashMap<>();
		while (j < n) {
			map.put(nums[j], map.getOrDefault(nums[j], 0) + 1);

			if (j - i + 1 == k) {
				res[i] = findSum(map, x);
				map.put(nums[i], map.getOrDefault(nums[i], 0) - 1);
				if (map.get(nums[i]) == 0) {
					map.remove(nums[i]);
				}
				i++;
			}
			j++;
		}

		return res;
	}

	private int findSum(HashMap<Integer, Integer> map, int x) {
		PriorityQueue<int[]> queue = new PriorityQueue<>((a, b) -> {
			if (a[0] == b[0]) {
				return Integer.compare(a[1], b[1]);
			}

			return Integer.compare(a[0], b[0]);
		});

		for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
			queue.add(new int[] { entry.getValue(), entry.getKey() });
			if (queue.size() > x) {
				queue.poll();
			}
		}

		int sum = 0;

		while (!queue.isEmpty()) {
			int[] temp = queue.poll();
			sum += temp[0] * temp[1];
		}

		return sum;
	}

	public static void main(String[] args) {
		int[] nums = { 1, 1, 2, 2, 3, 4, 2, 3 };
		int k = 6;
		int x = 2;
		Solution1 sol1 = new Solution1();
		System.out.println("Output: " + Arrays.toString(sol1.findXSum(nums, k, x)));
	}
}