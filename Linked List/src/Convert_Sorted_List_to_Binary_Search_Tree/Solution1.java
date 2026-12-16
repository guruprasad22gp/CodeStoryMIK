package Convert_Sorted_List_to_Binary_Search_Tree;

class TreeNode {
	int val;
	TreeNode left;
	TreeNode right;

	TreeNode(int val) {
		this.val = val;
		this.left = null;
		this.right = null;
	}
}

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

class BST {
	TreeNode add(int val, TreeNode root) {
		if (root == null) {
			return root = new TreeNode(val);
		}

		if (root.val > val) {
			root.left = add(val, root.left);
		} else {
			root.right = add(val, root.right);
		}
		return root;
	}

	void print(TreeNode root) {
		if (root == null) {
			return;
		}
		print(root.left);
		System.out.print(root.val + " ");
		print(root.right);
	}
}

public class Solution1 {
	public TreeNode sortedListToBST(ListNode head) {
		if (head == null) {
			return null;
		}

		if (head.next == null) {
			return new TreeNode(head.val);
		}

		ListNode slow = head;
		ListNode fast = head;
		ListNode slow_prev = null;

		while (fast != null && fast.next != null) {
			slow_prev = slow;
			slow = slow.next;
			fast = fast.next.next;
		}

		TreeNode root = new TreeNode(slow.val);
		slow_prev.next = null;
		root.left = sortedListToBST(head);
		root.right = sortedListToBST(slow.next);
		return root;
	}

	public static void main(String[] args) {
		int[] arr = { -10, -3, 0, 5, 9 };
		LinkedList ll = new LinkedList();
		ListNode head = null;
		for (int ele : arr) {
			head = ll.add(ele, head);
		}
		ll.print(head);

		Solution1 sol1 = new Solution1();
		TreeNode root = sol1.sortedListToBST(head);

		BST bst = new BST();
		bst.print(root);
	}
}
