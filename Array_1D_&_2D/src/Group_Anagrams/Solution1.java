package Group_Anagrams;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class Solution1 {
	public List<List<String>> groupAnagrams(String[] strs) {
		HashMap<String, List<String>> map = new HashMap<>();
		for (String s : strs) {
			char[] arr = s.toCharArray();
			Arrays.sort(arr);
			String str = new String(arr);
			map.computeIfAbsent(str, k -> new ArrayList<>()).add(s);
		}

		return new ArrayList<>(map.values());
	}

	public static void main(String[] args) {
		String[] strs = { "eat", "tea", "tan", "ate", "nat", "bat" };

		Solution1 sol1 = new Solution1();

		List<List<String>> res = sol1.groupAnagrams(strs);
		for (List<String> ls : res) {
			System.out.println(ls);
		}
	}
}