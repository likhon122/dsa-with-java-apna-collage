package linkedList;

public class ZigZag {

    public static class Node {

        int data;
        Node next;

        public Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    public static Node head;
    public static Node tail;

    // Add first
    public void addFirst(int data) {
        // Step 1: Create New node
        Node newNode = new Node(data);
        // If head is empty means no node exist then just initialize the new node head = tail = new node
        if (head == null) {
            head = tail = newNode;
            return;
        }
        // Step 2: New Node's next = head
        newNode.next = head; // Link
        // Step 3: Head = new node -> Now new head is the new node
        head = newNode;
    }

    // Print linked List
    public static void print() {
        Node temp = head;

        while (temp != null) {
            System.out.print(temp.data + "->");
            temp = temp.next;
        }
        System.out.println("null");
    }

    // Print linked List
    public static void printWithNode(Node printHead) {
        Node temp = printHead;

        while (temp != null) {
            System.out.print(temp.data + "->");
            temp = temp.next;
        }
        System.out.println("null");
    }

    // Find Middle
    static Node findMiddle(Node head) {
        Node slowP = head;
        Node fastP = head.next;

        while (fastP != null && fastP.next != null) {
            slowP = slowP.next;
            fastP = fastP.next.next;
        }

        return slowP; // Middle of the ll
    }

    // Reverse
    static Node reverse(Node reverseHead) {
        Node prev = null;
        Node current = tail = reverseHead;
        Node next;

        while (current != null) {
            // Next is the current next means head next
            next = current.next;
            // First time current. next is null then reverse the linked list
            current.next = prev;
            // Now prev is the current
            prev = current;
            // Now update the current to the current next
            current = next;
        }

        return prev;
    }

    // Merge
    static void merge(Node left, Node right) {
        Node nextL;
        Node nextR;

        while (left != null && right != null) {
            // store left next value in the left next variable
            nextL = left.next;
            // now left next is the right
            left.next = right;
            // Now store the right next value in the right next variable
            nextR = right.next;
            // Now the right next is the next left means zig zag value return to the next left to attach the zig zag fashion
            right.next = nextL;

            // update left-right value
            left = nextL;
            right = nextR;
        }
    }

    public static void zigzag() {
        // Find the middle
        Node middle = findMiddle(head);

        // Break into 2 part
        Node temp = middle.next;
        Node leftHalf = temp;
        middle.next = null;

        // Reverse the second half
        Node reversedHalf = reverse(leftHalf);

        // Merge/link into zig zag format
        merge(head, reversedHalf);

    }

    public static void main(String[] args) {
        ZigZag ll = new ZigZag();

        ll.addFirst(6);
        ll.addFirst(5);
        ll.addFirst(4);
        ll.addFirst(3);
        ll.addFirst(2);
        ll.addFirst(1);

        zigzag();
        print();
    }
}
