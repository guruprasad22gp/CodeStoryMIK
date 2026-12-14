package Find_Resultant_Array_After_Removing_Anagrams;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Solution1 {
	public List<String> removeAnagrams(String[] words) {
		List<String> res = new ArrayList<>();
		int i = 0;
		int n = words.length;

		while (i < n) {
			String str = convertString(i, words);
			int start = i;
			while (i + 1 < n && str.equals(convertString(i + 1, words))) {
				i++;
			}
			res.add(words[start]);
			i++;
		}

		return res;
	}

	private String convertString(int i, String[] words) {
		char[] arr = words[i].toCharArray();
		Arrays.sort(arr);
		return new String(arr);
	}

	public static void main(String[] args) {
		String[] words = { "a", "b", "c", "d", "e" };
		Solution1 sol1 = new Solution1();
		System.out.println("Output: " + sol1.removeAnagrams(words));
	}
}