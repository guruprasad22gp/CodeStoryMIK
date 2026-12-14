package Check_If_Digits_Are_Equal_in_String_After_Operations_I;

public class Solution1 {
	public boolean hasSameDigits(String s) {
		while (s.length() > 2) {
			String str = "";
			for (int i = 0; i < s.length() - 1; i++) {
				int first = s.charAt(i) - '0';
				int second = s.charAt(i + 1) - '0';
				int rem = (first + second) % 10;
				str += rem;
			}
			s = str;
		}

		return s.charAt(0) == s.charAt(1);
	}

	public static void main(String[] args) {
		String s = "312";
		Solution1 sol1 = new Solution1();
		System.out.println("Output: " + sol1.hasSameDigits(s));
	}
}