package Calculate_Money_in_Leetcode_Bank;

public class Solution2 {
	public int totalMoney(int n) {
		int completeWeek = n / 7;
		int remainingWeek = n % 7;
		int total = completeWeek * (56 + (completeWeek - 1) * 7) / 2;

		for (int i = 0; i < remainingWeek; i++) {
			total += ++completeWeek;
		}

		return total;
	}

	public static void main(String[] args) {
		int n = 20;
		Solution2 sol1 = new Solution2();
		System.out.println("Output: " + sol1.totalMoney(n));
	}
}