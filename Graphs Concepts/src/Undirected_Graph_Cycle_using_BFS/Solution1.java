package Undirected_Graph_Cycle_using_BFS;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;

public class Solution1 {
	public boolean isCycle(ArrayList<ArrayList<Integer>> adj) {
		int n = adj.size();
		boolean[] visited = new boolean[n];
		Queue<int[]> queue = new LinkedList<>();

		for (int i = 0; i < n; i++) {
			if (!visited[i]) {
				queue.add(new int[] { i, -1 });
				visited[i] = true;

				while (!queue.isEmpty()) {
					int[] temp = queue.poll();
					int u = temp[0];
					int parentU = temp[1];

					for (int v : adj.get(u)) {
						if (!visited[v]) {
							visited[v] = true;
							queue.add(new int[] { v, u });
						} else if (parentU != v) {
							return true;
						}
					}
				}
			}
		}

		return false;
	}

	public static void main(String[] args) {
		ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
		adj.add(new ArrayList<>(Arrays.asList(1, 2)));
		adj.add(new ArrayList<>(Arrays.asList(0, 2)));
		adj.add(new ArrayList<>(Arrays.asList(0, 1, 3)));
		adj.add(new ArrayList<>(Arrays.asList(2)));

		Solution1 sol1 = new Solution1();
		System.out.println("Output: " + sol1.isCycle(adj));
	}
}