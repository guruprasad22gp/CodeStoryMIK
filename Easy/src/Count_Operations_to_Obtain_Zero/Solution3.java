package Count_Operations_to_Obtain_Zero;

public class Solution3 {
	public int countOperations(int num1, int num2) {
		if (num1 == 0 || num2 == 0) {
			return 0;
		}

		if (num1 < num2) {
			int temp = num1;
			num1 = num2;
			num2 = temp;
		}
		return num1 / num2 + countOperations(num1 % num2, num2);
	}

	public static void main(String[] args) {
		int num1 = 2;
		int num2 = 3;
		Solution3 sol1 = new Solution3();
		System.out.println("Output: " + sol1.countOperations(num1, num2));
	}
}
