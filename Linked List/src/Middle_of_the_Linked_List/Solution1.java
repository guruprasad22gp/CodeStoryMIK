package Middle_of_the_Linked_List;

class ListNode {
	int val;
	ListNode next;

	ListNode(int val) {
		this.val = val;
		this.next = null;
	}
}

class LinkedList {
	int index = -1;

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
	public ListNode middleNode(ListNode head) {
		int n = 0;
		ListNode curr = head;
		while (curr != null) {
			curr = curr.next;
			n++;
		}

		n /= 2;
		curr = head;
		while (n > 0) {
			n--;
			curr = curr.next;
		}

		return curr;
	}

	public static void main(String[] args) {
		int[] arr = { 1, 2, 3 };
		ListNode root = null;

		LinkedList ll = new LinkedList();
		for (int ele : arr) {
			root = ll.add(ele, root);
		}
		ll.print(root);

		Solution1 sol1 = new Solution1();
		root = sol1.middleNode(root);
		ll.print(root);
	}
}
