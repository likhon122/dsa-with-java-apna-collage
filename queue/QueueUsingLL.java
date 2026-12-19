package queue;

public class QueueUsingLL {

    static class Node{
        int data;
        Node next;
        Node(int data){
            this.data = data;
            next = null;
        }
    }

    static class Queue{
        static Node head = null;
        static Node tail = null;

        // isEmpty
        public boolean isEmpty(){
            return head == null && tail == null;
        }

        // Add
        public void add(int value){
            Node newNode = new Node(value);
            if(head == null){
                head = tail = newNode;
                return;
            }
            tail.next = newNode;
            tail = newNode;
        }

        // Remove
        public int remove(){
            if(isEmpty()){
                System.out.println("Queue is empty.");
                return Integer.MIN_VALUE;
            }
            int front = head.data;
            if(head == tail){
                head = tail = null;
            }else {
                head = head.next;
            }
            return front;
        }

        // Peek
        public int peek(){
            if(isEmpty()){
                System.out.println("Queue is empty.");
                return Integer.MIN_VALUE;
            }
            return head.data;
        }
    }

    static void main(String[] args) {
        Queue q = new Queue();
        q.add(1);
        q.add(2);
        q.add(3);

        while (!q.isEmpty()){
            System.out.println(q.peek());
            q.remove();
        }
    }
}
