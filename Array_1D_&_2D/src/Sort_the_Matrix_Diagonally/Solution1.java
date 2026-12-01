package Sort_the_Matrix_Diagonally;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class Solution1 {
	public int[][] diagonalSort(int[][] mat) {
		int m = mat.length;
		int n = mat[0].length;
		HashMap<Integer, List<Integer>> map = new HashMap<>();

		for (int i = 0; i < m; i++) {
			for (int j = 0; j < n; j++) {
				int key = i - j;
				map.computeIfAbsent(key, k -> new ArrayList<>()).add(mat[i][j]);
			}
		}

		for (List<Integer> ls : map.values()) {
			ls.sort((a, b) -> {
				return Integer.compare(a, b);
			});
		}

		for (int i = 0; i < m; i++) {
			for (int j = 0; j < n; j++) {
				int key = i - j;
				mat[i][j] = map.get(key).removeFirst();
			}
		}

		return mat;
	}

	public static void main(String[] args) {
		int[][] mat = { { 3, 3, 1, 1 }, { 2, 2, 1, 2 }, { 1, 1, 1, 2 } };

		Solution1 sol1 = new Solution1();
		System.out.println("Before Sorting: ");
		for (int[] x : mat) {
			System.out.println(Arrays.toString(x));
		}

		int[][] res = sol1.diagonalSort(mat);
		System.out.println("After Sorting: ");
		for (int[] x : res) {
			System.out.println(Arrays.toString(x));
		}
	}
}
