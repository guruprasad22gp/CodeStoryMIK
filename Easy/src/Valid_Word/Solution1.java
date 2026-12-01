package Valid_Word;

public class Solution1 {
	public boolean isValid(String word) {
		if (word.length() < 3) {
			return false;
		}

		boolean vowel = false;
		boolean consonant = false;

		for (char ch : word.toCharArray()) {
			if (Character.isLetter(ch)) {
				ch = Character.toLowerCase(ch);
				if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
					vowel = true;
				} else {
					consonant = true;
				}
			} else if (!Character.isDigit(ch)) {
				return false;
			}
		}

		return vowel && consonant;

	}

	public static void main(String[] args) {
		String s = "234Ada@s";

		Solution1 sol1 = new Solution1();
		System.out.println("Output: " + sol1.isValid(s));
	}
}