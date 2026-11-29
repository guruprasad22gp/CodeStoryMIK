package Container_With_Most_Water;

public class Solution2 {
	public int maxArea(int[] height) {
		int maxFill = 0;
		int n = height.length;
		int i = 0;
		int j = n - 1;

		while (i < j) {
			maxFill = Math.max(maxFill, (j - i) * Math.min(height[i], height[j]));
			if (height[i] < height[j]) {
				i++;
			} else {
				j--;
			}
		}

		return maxFill;
	}

	public static void main(String[] args) {
		int[] nums = { 1, 8, 6, 2, 5, 4, 8, 3, 7 };
		Solution2 sol1 = new Solution2();
		System.out.println("Output: " + sol1.maxArea(nums));
	}
}