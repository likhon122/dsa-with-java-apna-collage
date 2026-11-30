package linkedList;

public class DoublyLL{
    public static class Node{
        int data;
        Node prev;
        Node next;

        public Node(int data){
            this.data = data;
            this.prev = null;
            this.next = null;
        }
    }

    public static Node head;
    public static Node tail;
    public static int size;

    // AddFirst
    public void addFirst(int value){
        size++;
        Node newNode = new Node(value);
        if(head == null){
            head = tail = newNode;
            return;
        }

        newNode.next = head;
        head.prev = newNode;
        head = newNode;
    }

    // Add last
    public void addLast(int value){
        Node newNode = new Node(value);
        size++;
        if(head == null){
            head = tail = newNode;
            return;
        }

        tail.next = newNode;
        newNode.prev = tail;
        tail = newNode;

    }

    // Remove First
    public int removeFirst(){
        if(head == null){
            System.out.println("DLL is empty");
            return Integer.MIN_VALUE;
        }

        size--;
        int value = head.data;

        if(size == 1){
            head = tail = null;
            return value;
        }

        head = head.next;
        head.prev = null;
        return value;

    }

    // Remove Last
    public int removeLast() {
        if (head == null) {
            System.out.println("DLL is empty");
            return Integer.MIN_VALUE;
        }

        int value = tail.data;
        if (head == tail) {
            head = tail = null;
            size = 0;
            return value;
        }

        size--;
        tail = tail.prev;
        tail.next = null;
        return value;
    }

    // Reverse
    public void reverse(){
        Node prev = null;
        Node current = tail = head;
        Node next;

        while (current != null){
            // In next variable save the current next
            next = current.next;
            // Current next is the previous (first time it's null then swap two the next value)
            current.next = prev;
            // Rotate the previous value to next value
            current.prev = next;
            // Make previous to the current
            prev = current;
            // Update the current to the next
            current = next;
        }
        // Point the head to the prev -> prev is the last node of the ll
        head = prev;
    }

    // Print
    public void print(){
        Node temp = head;
        System.out.print("null->");
        while (temp != null){
            System.out.print(temp.data + "<->");
            temp = temp.next;
        }
        System.out.println("null");
    }
    public static void main(String[] args){
        DoublyLL dll = new DoublyLL();
        dll.addFirst(3);
        dll.addFirst(2);
        dll.addFirst(1);
//        dll.print();

        dll.addLast(4);
//        dll.print();

//        dll.removeFirst();
//        dll.print();
//
//        dll.removeLast();
//        dll.print();

        dll.reverse();
        dll.print();
    }
}