package Group_Anagrams;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class Solution2 {
	public List<List<String>> groupAnagrams(String[] strs) {
		HashMap<String, List<String>> map = new HashMap<>();
		for (String s : strs) {
			int[] freq = new int[26];
			for (char ch : s.toCharArray()) {
				freq[ch - 'a']++;
			}

			String str = new String();
			for (int i = 0; i < 26; i++) {
				int count = freq[i];
				while (count > 0) {
					str += (char) (i + 'a');
					count--;
				}
			}
			map.computeIfAbsent(str, k -> new ArrayList<>()).add(s);
		}

		return new ArrayList<>(map.values());
	}

	public static void main(String[] args) {
		String[] strs = { "eat", "tea", "tan", "ate", "nat", "bat" };

		Solution2 sol1 = new Solution2();

		List<List<String>> res = sol1.groupAnagrams(strs);
		for (List<String> ls : res) {
			System.out.println(ls);
		}
	}
}