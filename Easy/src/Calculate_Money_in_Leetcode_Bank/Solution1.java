package Calculate_Money_in_Leetcode_Bank;

public class Solution1 {
	public int totalMoney(int n) {
		int total = 0;
		int money = 1;

		while (n > 0) {
			int startMoney = money;

			for (int day = 1; day <= Math.min(n, 7); day++) {
				total += startMoney;
				startMoney++;
			}

			money++;
			n -= 7;
		}

		return total;

	}

	public static void main(String[] args) {
		int n = 20;
		Solution1 sol1 = new Solution1();
		System.out.println("Output: " + sol1.totalMoney(n));
	}
}