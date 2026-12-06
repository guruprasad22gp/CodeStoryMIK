package Convert_Integer_to_the_Sum_of_Two_No_Zero_Integers;

import java.util.Arrays;

public class Solution1 {
	public int[] getNoZeroIntegers(int n) {
		int[] res = new int[2];

		for (int i = 1; i < n; i++) {
			int b = n - i;

			if (check(i) && check(b)) {
				res[0] = i;
				res[1] = b;
				break;
			}
		}

		return res;
	}

	private boolean check(int n) {
		while (n > 0) {
			if (n % 10 == 0) {
				return false;
			}

			n /= 10;
		}

		return true;
	}

	public static void main(String[] args) {
		int n = 11;
		Solution1 sol1 = new Solution1();
		System.out.println("Output: " + Arrays.toString(sol1.getNoZeroIntegers(n)));
	}
}