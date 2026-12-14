package Middle_of_the_Linked_List;

public class Solution2 {
	public ListNode middleNode(ListNode head) {
		ListNode slow = head;
		ListNode fast = head;
		while (fast != null && fast.next != null) {
			slow = slow.next;
			fast = fast.next.next;
		}

		return slow;
	}

	public static void main(String[] args) {
		int[] arr = { 1, 2, 3, 4 };
		ListNode root = null;

		LinkedList ll = new LinkedList();
		for (int ele : arr) {
			root = ll.add(ele, root);
		}
		ll.print(root);

		Solution2 sol1 = new Solution2();
		root = sol1.middleNode(root);
		ll.print(root);
	}

}
