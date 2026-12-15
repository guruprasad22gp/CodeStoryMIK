package DFS_of_Graph;

import java.util.ArrayList;
import java.util.Arrays;

public class Solution1 {
	public ArrayList<Integer> dfs(ArrayList<ArrayList<Integer>> adj) {
		ArrayList<Integer> res = new ArrayList<>();
		boolean[] visited = new boolean[adj.size()];
		DFS(0, adj, res, visited);
		return res;
	}

	private void DFS(int u, ArrayList<ArrayList<Integer>> adj, ArrayList<Integer> res, boolean[] visited) {
		visited[u] = true;
		res.add(u);
		for (int v : adj.get(u)) {
			if (!visited[v]) {
				DFS(v, adj, res, visited);
			}
		}
	}

	public static void main(String[] args) {
		ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
		adj.add(new ArrayList<>(Arrays.asList(2, 3, 1)));
		adj.add(new ArrayList<>(Arrays.asList(0)));
		adj.add(new ArrayList<>(Arrays.asList(0, 4)));
		adj.add(new ArrayList<>(Arrays.asList(0)));
		adj.add(new ArrayList<>(Arrays.asList(2)));

		Solution1 sol1 = new Solution1();
		System.out.println("Output: " + sol1.dfs(adj));
	}
}
