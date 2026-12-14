package Smallest_Number_With_All_Set_Bits;

public class Solution2 {
	public int smallestNumber(int n) {
		int res = 1;
		while (res < n) {
			res = 2 * res + 1;
		}

		return res;
	}

	public static void main(String[] args) {
		int n = 15;
		Solution2 sol1 = new Solution2();
		System.out.println("Output: " + sol1.smallestNumber(n));
	}
}