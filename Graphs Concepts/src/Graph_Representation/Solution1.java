package Graph_Representation;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Solution1 {
	public static void main(String[] args) {
		int numCourses = 2;
		int[][] prerequisites = { { 1, 0 }, { 0, 1 } };

		HashMap<Integer, List<Integer>> adj = new HashMap<>();
		for (int[] x : prerequisites) {
			int u = x[0];
			int v = x[1];
			adj.computeIfAbsent(u, k -> new ArrayList<>()).add(v);
		}

		for (Map.Entry<Integer, List<Integer>> entry : adj.entrySet()) {
			System.out.println(entry.getKey() + ": " + entry.getValue());
		}
	}
}
