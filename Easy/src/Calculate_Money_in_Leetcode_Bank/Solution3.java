package Calculate_Money_in_Leetcode_Bank;

public class Solution3 {
	public int totalMoney(int n) {
		int completeWeek = n / 7;
		int remainingWeek = n % 7;
		int total = completeWeek * (56 + (completeWeek - 1) * 7) / 2;
		total = total + remainingWeek * (1 + completeWeek + 1 + completeWeek + remainingWeek - 1) / 2;
		return total;
	}

	public static void main(String[] args) {
		int n = 20;
		Solution3 sol1 = new Solution3();
		System.out.println("Output: " + sol1.totalMoney(n));
	}
}