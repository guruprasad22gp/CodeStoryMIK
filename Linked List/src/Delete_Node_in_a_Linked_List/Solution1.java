package Delete_Node_in_a_Linked_List;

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
	public void deleteNode(ListNode node) {
		node.val = node.next.val;
		node.next = node.next.next;
	}

	public static void main(String[] args) {
		int[] arr = { 4, 5, 1, 9 };

		LinkedList ll = new LinkedList();
		ListNode root = null;
		for (int ele : arr) {
			root = ll.add(ele, root);
		}

		ll.print(root);

		Solution1 sol1 = new Solution1();
		sol1.deleteNode(root.next);

		ll.print(root);
	}
}
