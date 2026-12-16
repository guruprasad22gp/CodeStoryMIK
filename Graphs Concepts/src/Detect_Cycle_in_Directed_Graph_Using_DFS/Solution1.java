package Detect_Cycle_in_Directed_Graph_Using_DFS;

import java.util.ArrayList;
import java.util.Arrays;

public class Solution1 {
	public boolean isCyclic(ArrayList<ArrayList<Integer>> adj) {
		int n = adj.size();
		boolean[] visited = new boolean[n];
		boolean[] recursive = new boolean[n];
		for (int i = 0; i < n; i++) {
			if (!visited[i] && DFS(i, adj, visited, recursive)) {
				return true;
			}
		}
		return false;
	}

	private boolean DFS(int u, ArrayList<ArrayList<Integer>> adj, boolean[] visited, boolean[] recursive) {
		visited[u] = true;
		recursive[u] = true;

		for (int v : adj.get(u)) {
			if (!visited[v] && DFS(v, adj, visited, recursive)) {
				return true;
			} else if (recursive[v]) {
				return true;
			}
		}

		recursive[u] = false;
		return false;
	}

	public static void main(String[] args) {
		ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
		adj.add(new ArrayList<>(Arrays.asList(1)));
		adj.add(new ArrayList<>(Arrays.asList(2)));
		adj.add(new ArrayList<>(Arrays.asList(0, 3)));
		adj.add(new ArrayList<>()); // node 3 has no neighbours

		Solution1 sol1 = new Solution1();
		System.out.println("Output: " + sol1.isCyclic(adj));
	}
}