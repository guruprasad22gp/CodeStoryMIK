package Image_Overlap;

public class Solution1 {
	public int largestOverlap(int[][] img1, int[][] img2) {
		int n = img1.length;
		int res = 0;
		for (int row = -n + 1; row < n; row++) {
			for (int col = -n + 1; col < n; col++) {
				int count = countOverlap(row, col, img1, img2);
				res = Math.max(res, count);
			}
		}

		return res;
	}

	private int countOverlap(int row, int col, int[][] arr1, int[][] arr2) {
		int n = arr1.length;
		int count = 0;
		for (int i = 0; i < n; i++) {
			for (int j = 0; j < n; j++) {
				int r = i + row;
				int c = j + col;

				if (r < 0 || c < 0 || r >= n || c >= n) {
					continue;
				}

				if (arr1[i][j] == 1 && arr2[r][c] == 1) {
					count++;
				}
			}
		}

		return count;
	}

	public static void main(String[] args) {
		int[][] img1 = { { 1, 1, 0 }, { 0, 1, 0 }, { 0, 1, 0 } };
		int[][] img2 = { { 0, 0, 0 }, { 0, 1, 1 }, { 0, 0, 1 } };

		Solution1 sol1 = new Solution1();
		System.out.println("Output: " + sol1.largestOverlap(img1, img2));
	}
}