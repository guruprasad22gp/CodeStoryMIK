package Linked_List_Random_Node;

import java.util.Random;

class Solutions {
	ListNode root;
	Random random = new Random();

	public Solutions(ListNode head) {
		root = head;
	}

	public int getRandom() {
		int count = 1;
		ListNode curr = root;
		int res = 0;

		while (curr != null) {
			if (random.nextInt(count) == 0) {
				res = curr.val;
			}
			count++;
			curr = curr.next;
		}

		return res;
	}
}

public class Solution2 {
	public static void main(String[] args) {
		int[] arr = { 1, 2, 3 };
		ListNode root = null;
		LinkedList ll = new LinkedList();
		for (int ele : arr) {
			root = ll.add(root, ele);
		}
		ll.print(root);

		Solutions sol1 = new Solutions(root);
		System.out.println("Outut: " + sol1.getRandom());
	}
}
