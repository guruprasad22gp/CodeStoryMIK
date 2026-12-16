package Topological_Sorting_Using_DFS;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Stack;

public class Solution1 {
	ArrayList<Integer> topoSort(ArrayList<ArrayList<Integer>> adj) {
		int n = adj.size();
		Stack<Integer> stack = new Stack<>();
		boolean[] visited = new boolean[n];
		for (int i = 0; i < n; i++) {
			if (!visited[i]) {
				DFS(i, adj, visited, stack);
			}
		}

		ArrayList<Integer> res = new ArrayList<>();
		while (!stack.isEmpty()) {
			res.add(stack.pop());
		}
		return res;
	}

	private void DFS(int u, ArrayList<ArrayList<Integer>> adj, boolean[] visited, Stack<Integer> stack) {
		visited[u] = true;

		for (int v : adj.get(u)) {
			if (!visited[v]) {
				DFS(v, adj, visited, stack);
			}
		}

		stack.add(u);
	}

	public static void main(String[] args) {
		ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
		adj.add(new ArrayList<>()); // node 0: no neighbours
		adj.add(new ArrayList<>(Arrays.asList(3)));
		adj.add(new ArrayList<>(Arrays.asList(3)));
		adj.add(new ArrayList<>()); // node 3: no neighbours
		adj.add(new ArrayList<>(Arrays.asList(1, 0)));
		adj.add(new ArrayList<>(Arrays.asList(0, 2)));
		Solution1 sol1 = new Solution1();
		System.out.println("Output: " + sol1.topoSort(adj));
	}
}
