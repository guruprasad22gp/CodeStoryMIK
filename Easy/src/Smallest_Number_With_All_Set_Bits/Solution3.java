package Smallest_Number_With_All_Set_Bits;

public class Solution3 {
	public int smallestNumber(int n) {
		int noOfBit = (int) (Math.log(n) / Math.log(2)) + 1;
		return (1 << noOfBit) - 1;
	}

	public static void main(String[] args) {
		int n = 15;
		Solution3 sol1 = new Solution3();
		System.out.println("Output: " + sol1.smallestNumber(n));
	}
}