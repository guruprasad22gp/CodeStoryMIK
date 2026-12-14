package Coin_Change_II;

public class Solution1 {
	int n;

	public int change(int amount, int[] coins) {
		n = coins.length;
		return solve(0, amount, coins);
	}

	private int solve(int i, int amount, int[] coins) {
		if (amount == 0) {
			return 1;
		}

		if (i == coins.length) {
			return 0;
		}

		int take = 0;
		if (coins[i] <= amount) {
			take = solve(i, amount - coins[i], coins);
		}

		int skip = solve(i + 1, amount, coins);
		return (skip + take);
	}

	public static void main(String[] args) {
		int amount = 5;
		int[] coins = { 1, 2, 5 };
		Solution1 sol1 = new Solution1();
		System.out.println("Output: " + sol1.change(amount, coins));
	}
}