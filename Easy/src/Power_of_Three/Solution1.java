package Power_of_Three;

public class Solution1 {
	public boolean isPowerOfThree(int n) {
		if (n < 1) {
			return false;
		}
		while (n % 3 == 0) {
			n /= 3;
		}

		return n == 1;
	}

	public static void main(String[] args) {
		int n = 900;
		Solution1 sol1 = new Solution1();
		System.out.println("Output: " + sol1.isPowerOfThree(n));
	}
}