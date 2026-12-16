package Linked_List_Random_Node;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

class ListNode {
	int val;
	ListNode next;

	ListNode(int val) {
		this.val = val;
		this.next = null;
	}
}

class LinkedList {
	ListNode add(ListNode root, int val) {
		if (root == null) {
			return root = new ListNode(val);
		}

		ListNode curr = root;
		while (curr.next != null) {
			curr = curr.next;
		}
		curr.next = new ListNode(val);
		return root;
	}

	void print(ListNode root) {
		System.out.print("Output: ");
		while (root != null) {
			System.out.print(root.val + " ");
			root = root.next;
		}
		System.out.println();
	}
}

class Solution {
	List<Integer> arr;
	Random random = new Random();

	public Solution(ListNode head) {
		arr = new ArrayList<>();
		while (head != null) {
			arr.add(head.val);
			head = head.next;
		}
	}

	public int getRandom() {
		return arr.get(random.nextInt(arr.size()));
	}
}

public class Solution1 {
	public static void main(String[] args) {
		int[] arr = { 1, 2, 3 };
		ListNode root = null;
		LinkedList ll = new LinkedList();
		for (int ele : arr) {
			root = ll.add(root, ele);
		}
		ll.print(root);

		Solution sol1 = new Solution(root);
		System.out.println("Outut: " + sol1.getRandom());
	}
}
