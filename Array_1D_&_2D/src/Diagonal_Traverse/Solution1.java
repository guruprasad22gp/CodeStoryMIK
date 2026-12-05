package Diagonal_Traverse;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Solution1 {
	public int[] findDiagonalOrder(int[][] mat) {
		HashMap<Integer, List<Integer>> map = new HashMap<>();
		int m = mat.length;
		int n = mat[0].length;
		for (int i = 0; i < m; i++) {
			for (int j = 0; j < n; j++) {
				int key = i + j;
				map.computeIfAbsent(key, k -> new ArrayList<>()).add(mat[i][j]);
			}
		}
		int i = 0;
		int[] res = new int[m * n];
		for (Map.Entry<Integer, List<Integer>> entry : map.entrySet()) {
			int key = entry.getKey();
			List<Integer> ls = entry.getValue();

			if (key % 2 == 0) {
				Collections.reverse(ls);
			}

			for (int ele : ls) {
				res[i++] = ele;
			}
		}
		return res;
	}

	public static void main(String[] args) {
		int[][] mat = { { 1, 2, 3 }, { 4, 5, 6 }, { 7, 8, 9 } };
		Solution1 sol1 = new Solution1();
		System.out.println("Output: " + Arrays.toString(sol1.findDiagonalOrder(mat)));
	}
}