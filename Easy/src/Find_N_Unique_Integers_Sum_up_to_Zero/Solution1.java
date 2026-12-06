package Find_N_Unique_Integers_Sum_up_to_Zero;

import java.util.Arrays;

public class Solution1 {
	public int[] sumZero(int n) {
		int i = 0;
		int j = 1;
		int[] res = new int[n];
		while (i + 1 < n) {
			res[i] = j;
			res[i + 1] = -j;
			j++;
			i += 2;
		}
		return res;
	}

	public static void main(String[] args) {
		int n = 6;
		Solution1 sol1 = new Solution1();
		System.out.println("Output: " + Arrays.toString(sol1.sumZero(n)));
	}
}