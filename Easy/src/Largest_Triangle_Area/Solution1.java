package Largest_Triangle_Area;

public class Solution1 {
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

					double a = (double) Math.hypot((x2 - x1), (y2 - y1));
					double b = (double) Math.hypot((x3 - x2), (y3 - y2));
					double c = (double) Math.hypot((x1 - x3), (y1 - y3));

					double sp = (a + b + c) * 0.5;
					double prod = sp * (sp - a) * (sp - b) * (sp - c);
					double area = prod > 0 ? Math.sqrt(prod) : 0;

					maxArea = Math.max(area, maxArea);
				}
			}
		}
		return maxArea;
	}

	public static void main(String[] args) {
		int points[][] = { { 0, 0 }, { 0, 1 }, { 1, 0 }, { 0, 2 }, { 2, 0 } };

		Solution1 sol1 = new Solution1();
		System.out.println("Output: " + sol1.largestTriangleArea(points));
	}
}