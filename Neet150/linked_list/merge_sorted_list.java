package linked_list;

public class merge_sorted_list {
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

    static void printList(ListNode head) {
        for (ListNode p = head; p != null; p = p.next) {
            System.out.print(p.val + " -> ");
        }
        System.out.println("null");
    }

    static ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode dummy = new ListNode(0);
        ListNode mergeHead = dummy;
        while (list1 != null && list2 != null) {
            if (list1.val <= list2.val) {
                mergeHead.next = list1;
                list1 = list1.next;
            } else {
                mergeHead.next = list2;
                list2 = list2.next;
            }
            mergeHead = mergeHead.next;
        }
        mergeHead.next = (list1 != null) ? list1 : list2;
        return dummy.next;
    }

    static ListNode mergeTwoListsR(ListNode list1, ListNode list2) {
        if (list1 == null) {
            return list2;
        }
        if (list2 == null) {
            return list1;
        }
        if (list1.val <= list2.val) {
            list1.next = mergeTwoLists(list1.next, list2);
            return list1;
        } else {
            list2.next = mergeTwoLists(list1, list2.next);
            return list2;
        }
    }

    public static void main(String args[]) {
        int[] list1 = { 1, 2, 4 };
        int[] list2 = { 3, 5, 6 };
        ListNode dummy1 = new ListNode();
        ListNode dummy2 = new ListNode();
        ListNode curr1 = dummy1;
        for (int val : list1) {
            curr1.next = new ListNode(val);
            curr1 = curr1.next;
        }
        ListNode curr2 = dummy2;
        ListNode head1 = dummy1.next;
        for (int val : list2) {
            curr2.next = new ListNode(val);
            curr2 = curr2.next;
        }

        ListNode head2 = dummy2.next;
        System.out.println("First Linked List is : ");
        for (ListNode p = head1; p != null; p = p.next) {
            System.out.print(p.val + " -> ");
        }
        System.out.println();
        System.out.println("Second Linked List is : ");
        for (ListNode p = head2; p != null; p = p.next) {
            System.out.print(p.val + " -> ");
        }

        System.out.println();
        System.out.println("Resulted Linked List is : ");
        ListNode reversed = mergeTwoLists(head1, head2);
        for (ListNode p = reversed; p != null; p = p.next) {
            System.out.print(p.val + " -> ");
        }
        System.out.println("null"); // 3 -> 2 -> 1 -> 0 -> null
    }
}
