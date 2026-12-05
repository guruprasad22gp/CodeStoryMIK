package Maximum_Area_of_Longest_Diagonal_Rectangle;

public class Solution1 {
	public int areaOfMaxDiagonal(int[][] dimensions) {
		int maxArea = 0;
		int max = 0;
		for (int[] x : dimensions) {
			int area = x[0] * x[0] + x[1] * x[1];
			if (area == maxArea) {
				max = Math.max(x[0] * x[1], max);
			}
			if (area > maxArea) {
				maxArea = area;
				max = x[0] * x[1];
			}
		}

		return max;
	}

	public static void main(String[] args) {
		int[][] dimensions = { { 3, 4 }, { 4, 3 } };
		Solution1 sol1 = new Solution1();
		System.out.println("Output: " + sol1.areaOfMaxDiagonal(dimensions));
	}
}