package Delete_the_Middle_Node_of_a_Linked_List;

public class Solution2 {
	public ListNode deleteMiddle(ListNode head) {
		if (head.next == null) {
			return null;
		}

		int n = 0;
		ListNode curr = head;
		while (curr != null) {
			n++;
			curr = curr.next;
		}

		n = n / 2;
		curr = head;
		while (n > 1) {
			curr = curr.next;
			n--;
		}

		curr.next = curr.next.next;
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

		Solution2 sol1 = new Solution2();
		root = sol1.deleteMiddle(root);
		ll.print(root);
	}
}
