package Power_of_Three;

public class Solution2 {
	public boolean isPowerOfThree(int n) {
		if (n == 0) {
			return false;
		}
		return solve(n);
	}

	private boolean solve(int n) {
		if (n == 1) {
			return true;
		}

		return n % 3 == 0 && solve(n / 3);
	}

	public static void main(String[] args) {
		int n = 900;
		Solution2 sol1 = new Solution2();
		System.out.println("Output: " + sol1.isPowerOfThree(n));
	}
}