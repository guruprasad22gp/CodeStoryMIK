package Largest_Triangle_Area;

public class Solution2 {
	public double largestTriangleArea(int[][] points) {
		double maxArea = 0;
		int n = points.length;

		for (int i = 0; i < n; i++) {
			int x1 = points[i][0];
			int y1 = points[i][1];

			for (int j = i + 1; j < n; j++) {
				int x2 = points[j][0];
				int y2 = points[j][1];

				for (int k = j + 1; k < n; k++) {
					int x3 = points[k][0];
					int y3 = points[k][1];

					double area = 0.5 * Math.abs(x1 * (y2 - y3) + x2 * (y3 - y1) + x3 * (y1 - y2));
					maxArea = Math.max(area, maxArea);
				}
			}
		}
		return maxArea;
	}

	public static void main(String[] args) {
		int points[][] = { { 0, 0 }, { 0, 1 }, { 1, 0 }, { 0, 2 }, { 2, 0 } };

		Solution2 sol1 = new Solution2();
		System.out.println("Output: " + sol1.largestTriangleArea(points));
	}
}