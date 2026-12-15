package Undirected_Graph_Cycle_using_DFS;

import java.util.ArrayList;
import java.util.Arrays;

public class Solution1 {
	public boolean isCycle(ArrayList<ArrayList<Integer>> adj) {
		int n = adj.size();
		boolean[] visited = new boolean[n];

		for (int i = 0; i < n; i++) {
			if (!visited[i]) {
				if (DFS(i, -1, adj, visited)) {
					return true;
				}
			}
		}

		return false;
	}

	private boolean DFS(int u, int parentU, ArrayList<ArrayList<Integer>> adj, boolean[] visited) {
		visited[u] = true;

		for (int v : adj.get(u)) {
			if (!visited[v]) {
				if (DFS(v, u, adj, visited)) {
					return true;
				}
			} else if (v != parentU) {
				return true;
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