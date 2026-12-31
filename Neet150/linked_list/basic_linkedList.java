package linked_list;

public class basic_linkedList {

    static class Node {
        int data;
        Node next;

        public Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    static class SinglyLinkedList {
        private Node head;
        private Node tail;
        public static int size = 0;

        public Node getHead() {
            return head;
        }

        // Adding element
        public void addFirst(int data) {
            Node newNode = new Node(data);
            size++;
            if (head == null) {
                head = tail = newNode;
                return;
            }
            newNode.next = head;
            head = newNode;
        }

        public void addLast(int data) {
            Node newNode = new Node(data);
            size++;
            if (head == null) {
                head = tail = newNode;
                return;
            }
            tail.next = newNode;
            tail = newNode;
        }

        public void addMiddle(int data, int index) {
            if (index == 0) {
                addFirst(data);
                return;
            }
            if (index > size) {
                System.out.println("Out of Index!");
                return;
            }
            if (index == size) {
                addLast(data);
                return;
            }
            Node newNode = new Node(data);
            Node temp = head;
            size++;
            int i = 0;
            while (i < index - 1) {
                temp = temp.next;
                i++;
            }
            newNode.next = temp.next;
            temp.next = newNode;
        }

        // Removing elements
        public int RemoveFirst() {
            int val = head.data;
            if (size == 0) {
                return Integer.MIN_VALUE;
            } else if (size == 1) {
                head = tail = null;
                size--;
                return val;
            }

            head = head.next;
            size--;
            return val;
        }

        public int RemoveLast() {
            int val = head.data;
            if (size == 0) {
                return Integer.MIN_VALUE;
            } else if (size == 1) {
                head = tail = null;
                size--;
                return val;
            }
            Node temp = head;
            for (int i = 0; i < size - 2; i++) {
                temp = temp.next;
            }

            temp.next = null;
            tail = temp;
            return val;
        }

        public int Search(int data) {
            Node temp = head;

            int i = 0;
            while (temp != null) {
                if (temp.data == data) {
                    return i;
                }
                temp = temp.next;
                i++;
            }
            return -1;
        }

        public void printList() {
            printFrom(head);
            System.out.printf("Size of the list is %d%n", size);
        }

        public static void printFrom(Node node) {
            StringBuilder sb = new StringBuilder();
            while (node != null) {
                sb.append(node.data).append(" -> ");
                node = node.next;
            }
            sb.append("null");
            System.out.println(sb);
        }

    }

    public static void main(String args[]) {
        SinglyLinkedList list = new SinglyLinkedList();
        list.addLast(0);
        list.addLast(1);
        list.addLast(2);
        list.addLast(3);
        // System.out.println(list.RemoveFirst());
        // System.out.println(list.RemoveLast());
        // System.out.println(list.Search(20));
        list.printList();
        // System.out.println();
    }
}
