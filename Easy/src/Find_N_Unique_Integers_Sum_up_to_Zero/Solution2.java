package Find_N_Unique_Integers_Sum_up_to_Zero;

import java.util.Arrays;

public class Solution2 {
	public int[] sumZero(int n) {
		int i = 0;
		int j = n - 1;
		int ele = 1;
		int[] res = new int[n];
		while (i < j) {
			res[i] = ele;
			res[j] = -ele;
			j--;
			i++;
			ele++;
		}
		return res;
	}

	public static void main(String[] args) {
		int n = 6;
		Solution2 sol1 = new Solution2();
		System.out.println("Output: " + Arrays.toString(sol1.sumZero(n)));
	}
}