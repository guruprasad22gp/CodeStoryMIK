package Convert_Binary_Number_in_a_Linked_List_to_Integer;

class Node {
	int val;
	Node next;

	Node(int val) {
		this.val = val;
		this.next = null;
	}
}

class LinkedList {
	Node add(Node head, int val) {

		if (head == null) {
			head = new Node(val);
			return head;
		}

		Node curr = head;

		while (curr.next != null) {
			curr = curr.next;
		}

		curr.next = new Node(val);
		return head;
	}

	void print(Node head) {
		Node curr = head;

		while (curr != null) {
			System.out.print(curr.val + " ");
			curr = curr.next;
		}
	}
}

public class Solution1 {
	public int getDecimalValue(Node head) {
		int total = 0;

		while (head != null) {
			total = total * 2 + head.val;
			head = head.next;
		}

		return total;
	}

	public static void main(String[] args) {
		Node head = null;

		LinkedList ll = new LinkedList();
		int[] arr = { 1, 0, 1 };
		for (int ele : arr) {
			head = ll.add(head, ele);
		}
		ll.print(head);

		Solution1 sol1 = new Solution1();
		System.out.println("Output: " + sol1.getDecimalValue(head));
	}
}