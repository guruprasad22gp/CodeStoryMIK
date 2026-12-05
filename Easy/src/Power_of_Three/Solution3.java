package Power_of_Three;

public class Solution3 {
	public boolean isPowerOfThree(int n) {
		if (n < 1) {
			return false;
		}
		double x = Math.log10(n) / Math.log10(3);
		return x == (int) x;
	}

	public static void main(String[] args) {
		int n = 243;
		Solution3 sol1 = new Solution3();
		System.out.println("Output: " + sol1.isPowerOfThree(n));
	}
}