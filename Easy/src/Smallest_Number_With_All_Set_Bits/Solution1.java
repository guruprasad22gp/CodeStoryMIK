package Smallest_Number_With_All_Set_Bits;

public class Solution1 {
	public int smallestNumber(int n) {
		while ((n & (n + 1)) != 0) {
			n++;
		}
		return n;
	}

	public static void main(String[] args) {
		int n = 7;
		Solution1 sol1 = new Solution1();
		System.out.println("Output: " + sol1.smallestNumber(n));
	}
}