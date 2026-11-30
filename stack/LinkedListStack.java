package stack;

public class LinkedListStack {

    static class Node{
        int data;
        Node next;

        public Node(int data){
            this.data = data;
            this.next = null;
        }
    }

    static class Stack{
        Node head = null;

        // isEmpty
        public boolean isEmpty(){
            return head == null;
        }

        // Push
        public void push(int value){
            Node newNode = new Node(value);
            if(isEmpty()){
                head = newNode;
                return;
            }
            newNode.next = head;
            head = newNode;
        }

        // Pop
        public int pop(){
            if(isEmpty()) return -1;

            int popValue = head.data;
            head = head.next;
            return popValue;
        }

        // Peek
        public int peek(){
            if(isEmpty()) return -1;

            return head.data;
        }

    }

    static void main(String[] args) {
        Stack stack = new Stack();

        stack.push(3);
        stack.push(2);
        stack.push(1);

        while (!stack.isEmpty()){
            System.out.println(stack.peek());
            stack.pop();
        }
    }

}
