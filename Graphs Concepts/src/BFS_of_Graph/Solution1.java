package BFS_of_Graph;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;

public class Solution1 {
	public ArrayList<Integer> bfs(ArrayList<ArrayList<Integer>> adj) {
		int n = adj.size();

		boolean[] visited = new boolean[n];
		ArrayList<Integer> res = new ArrayList<>();
		Queue<Integer> queue = new LinkedList<>();

		queue.add(0);
		visited[0] = true;
		res.add(0);

		while (!queue.isEmpty()) {
			int u = queue.poll();

			for (int v : adj.get(u)) {
				if (!visited[v]) {
					visited[v] = true;
					res.add(v);
					queue.add(v);
				}
			}
		}

		return res;
	}

	public static void main(String[] args) {
		ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
		adj.add(new ArrayList<>(Arrays.asList(2, 3, 1)));
		adj.add(new ArrayList<>(Arrays.asList(0)));
		adj.add(new ArrayList<>(Arrays.asList(0, 4)));
		adj.add(new ArrayList<>(Arrays.asList(0)));
		adj.add(new ArrayList<>(Arrays.asList(2)));

		Solution1 sol1 = new Solution1();
		System.out.println("Output: " + sol1.bfs(adj));
	}
}