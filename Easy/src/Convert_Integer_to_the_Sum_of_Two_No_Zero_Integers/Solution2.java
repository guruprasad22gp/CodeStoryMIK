package Convert_Integer_to_the_Sum_of_Two_No_Zero_Integers;

import java.util.Arrays;

public class Solution2 {
	public int[] getNoZeroIntegers(int n) {
		int a = n;
		int b = 0;
		int placeHolder = 1;

		while (n > 1) {
			int take = 1;

			if (n % 10 == 1) {
				take = 2;
			}

			a = a - take * placeHolder;
			b = b + placeHolder * take;
			n = (n - take) / 10;
			placeHolder *= 10;
		}
		return new int[] { a, b };
	}

	public static void main(String[] args) {
		int n = 1121;
		Solution2 sol1 = new Solution2();
		System.out.println("Output: " + Arrays.toString(sol1.getNoZeroIntegers(n)));
	}
}