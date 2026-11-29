package Container_With_Most_Water;

public class Solution1 {
	public int maxArea(int[] height) {
		int maxFill = 0;
		int n = height.length;
		for (int i = 0; i < n; i++) {
			for (int j = i + 1; j < n; j++) {
				maxFill = Math.max(maxFill, (j - i) * Math.min(height[i], height[j]));
			}
		}
		return maxFill;
	}

	public static void main(String[] args) {
		int[] nums = { 1, 8, 6, 2, 5, 4, 8, 3, 7 };
		Solution1 sol1 = new Solution1();
		System.out.println("Output: " + sol1.maxArea(nums));
	}
}
