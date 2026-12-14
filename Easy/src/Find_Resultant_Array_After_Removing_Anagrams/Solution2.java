package Find_Resultant_Array_After_Removing_Anagrams;

import java.util.ArrayList;
import java.util.List;

public class Solution2 {
	public List<String> removeAnagrams(String[] words) {
		int i = 1;
		List<String> res = new ArrayList<>();
		res.add(words[0]);
		int n = words.length;
		while (i < n) {
			while (i < n && check(words[i], res.getLast())) {
				i++;
			}
			if (i >= n) {
				break;
			}

			res.add(words[i]);
			i++;
		}
		return res;
	}

	private boolean check(String s1, String s2) {
		int[] arr = new int[26];
		for (char ch : s1.toCharArray()) {
			arr[ch - 'a']++;
		}

		for (char ch : s2.toCharArray()) {
			arr[ch - 'a']--;
		}

		for (int ele : arr) {
			if (ele != 0) {
				return false;
			}
		}

		return true;
	}

	public static void main(String[] args) {
		String[] words = { "abba", "baba", "bbaa", "cd", "cd" };
		Solution2 sol1 = new Solution2();
		System.out.println("Output: " + sol1.removeAnagrams(words));
	}
}