package Delete_the_Middle_Node_of_a_Linked_List;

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
		while (root != null) {
			System.out.print(root.val + " ");
			root = root.next;
		}
		System.out.println();
	}
}

public class Solution1 {
	public ListNode deleteMiddle(ListNode head) {
		if (head.next == null) {
			return null;
		}
		ListNode slow = head;
		ListNode fast = head;
		ListNode prev = null;

		while (fast != null && fast.next != null) {
			prev = slow;
			slow = slow.next;
			fast = fast.next.next;
		}

		prev.next = slow.next;
		return head;
	}

	public static void main(String[] args) {
		int[] arr = { 1, 3, 4, 7, 1, 2, 6 };
		ListNode root = null;
		LinkedList ll = new LinkedList();
		for (int ele : arr) {
			root = ll.add(ele, root);
		}
		ll.print(root);

		Solution1 sol1 = new Solution1();
		root = sol1.deleteMiddle(root);
		ll.print(root);
	}
}
