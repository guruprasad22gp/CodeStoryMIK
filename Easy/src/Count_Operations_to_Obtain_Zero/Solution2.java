package Count_Operations_to_Obtain_Zero;

public class Solution2 {
	public int countOperations(int num1, int num2) {
		int op = 0;

		while (num1 > 0 && num2 > 0) {
			if (num1 < num2) {
				op += num2 / num1;
				num2 = num2 % num1;
			} else {
				op += num1 / num2;
				num1 = num1 % num2;
			}
		}

		return op;
	}

	public static void main(String[] args) {
		int num1 = 2;
		int num2 = 3;
		Solution2 sol1 = new Solution2();
		System.out.println("Output: " + sol1.countOperations(num1, num2));
	}
}
