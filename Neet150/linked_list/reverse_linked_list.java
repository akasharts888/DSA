package linked_list;

public class reverse_linked_list {
    // Definition for singly-linked list.
    static class ListNode {
        int val;
        ListNode next;

        ListNode() {
        }

        ListNode(int val) {
            this.val = val;
        }

        ListNode(int val, ListNode next) {
            this.val = val;
            this.next = next;
        }
    }

    static ListNode reverseList(ListNode head) {
        if (head == null) {
            return null;
        }

        ListNode newHead = head;
        if (head.next != null) {
            newHead = reverseList(head.next);
            head.next.next = head;
        }
        head.next = null;

        return newHead;
    }

    public static void main(String args[]) {
        int[] values = { 0, 1, 2, 3 };
        ListNode dummy = new ListNode();
        ListNode curr = dummy;
        for (int val : values) {
            curr.next = new ListNode(val);
            curr = curr.next;
        }
        ListNode head = dummy.next;
        System.out.println("Linked List is : ");
        for (ListNode p = head; p != null; p = p.next) {
            System.out.print(p.val + " -> ");
        }

        System.out.println();
        System.out.println("Resulted Linked List is : ");
        ListNode reversed = reverseList(head);
        for (ListNode p = reversed; p != null; p = p.next) {
            System.out.print(p.val + " -> ");
        }
        System.out.println("null"); // 3 -> 2 -> 1 -> 0 -> null
    }
}
