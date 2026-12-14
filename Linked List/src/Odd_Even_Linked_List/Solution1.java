package Odd_Even_Linked_List;

class ListNode {
	int val;
	ListNode next;

	ListNode(int val) {
		this.val = val;
		this.next = null;
	}
}

class LinkedList {
	ListNode add(int val, ListNode root) {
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

public class Solution1 {
	public ListNode oddEvenList(ListNode head) {
		if (head == null || head.next == null) {
			return head;
		}
		ListNode odd = head;
		ListNode even = head.next;
		ListNode evenStart = even;

		while (even != null && even.next != null) {
			odd.next = even.next;
			even.next = even.next.next;
			odd = odd.next;
			even = even.next;
		}

		odd.next = evenStart;
		return head;
	}

	public static void main(String[] args) {
		int[] nums = { 2, 1, 3, 5, 6, 4, 7 };
		LinkedList ll = new LinkedList();
		ListNode root = null;
		for (int ele : nums) {
			root = ll.add(ele, root);
		}
		ll.print(root);

		Solution1 sol1 = new Solution1();
		root = sol1.oddEvenList(root);
		ll.print(root);
	}
}
