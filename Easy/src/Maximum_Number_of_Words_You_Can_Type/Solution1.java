package Maximum_Number_of_Words_You_Can_Type;

import java.util.HashSet;

public class Solution1 {
	public int canBeTypedWords(String text, String brokenLetters) {
		HashSet<Character> set = new HashSet<>();
		for (char ch : brokenLetters.toCharArray()) {
			set.add(ch);
		}

		String[] arr = text.split(" ");
		int count = 0;
		for (String s : arr) {
			boolean isValid = true;
			for (char ch : s.toCharArray()) {
				if (set.contains(ch)) {
					isValid = false;
					break;
				}
			}

			if (isValid) {
				count++;
			}
		}
		return count;
	}

	public static void main(String[] args) {
		String text = "hello world";
		String brokenLetters = "ad";

		Solution1 sol1 = new Solution1();
		System.out.println("Output: " + sol1.canBeTypedWords(text, brokenLetters));
	}
}
