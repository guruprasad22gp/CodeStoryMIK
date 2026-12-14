package Linked_List_Cycle_II;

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
	public ListNode detectCycle(ListNode head) {
		if (head == null) {
			return null;
		}

		ListNode slow = head;
		ListNode fast = head;

		while (fast != null && fast.next != null) {
			slow = slow.next;
			fast = fast.next.next;

			if (slow == fast) {
				slow = head;
				while (slow != fast) {
					slow = slow.next;
					fast = fast.next;
				}

				return slow;
			}
		}

		return null;
	}

	public static void main(String[] args) {
		ListNode head = new ListNode(3);
		ListNode n2 = new ListNode(2);
		ListNode n3 = new ListNode(0);
		ListNode n4 = new ListNode(-4);

		head.next = n2;
		n2.next = n3;
		n3.next = n4;
		n4.next = n2; // pos = 1: the tail points back to the node at index 1

		Solution1 sol1 = new Solution1();
		System.out.println("Output: " + sol1.detectCycle(head).val);
	}
}
