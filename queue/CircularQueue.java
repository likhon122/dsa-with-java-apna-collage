package queue;

public class CircularQueue {

    static class Queue{
        static int[] arr;
        static int size;
        static int front = -1;
        static int rear = -1;

        public Queue(int size){
            arr = new int[size];
            Queue.size = size;
        }

        // isEmpty
        public boolean isEmpty(){
            return rear == -1 && front == -1;
        }

        // Is Full
        public boolean isFull(){
            return (rear + 1) % size == front;
        }

        // Add
        public void add(int value){
            if(isFull()){
                System.out.println("Queue is full.");
                return;
            }
            // First time
            if(front == -1){
                front = 0;
            }
            rear = (rear + 1) % size;
            arr[rear] = value;
        }

        // Remove
        public int remove(){
            if(isEmpty()){
                System.out.println("Queue is empty.");
                return Integer.MIN_VALUE;
            }
            int deletedValue = arr[front];
            // Last element
            if(front == rear){
                front = rear = -1;
            }else {
                front = (front + 1) % size;
            }

            return deletedValue;
        }

        // Peek
        public int peek(){
            if(isEmpty()){
                System.out.println("Queue is empty.");
                return Integer.MIN_VALUE;
            }
            return arr[front];
        }
    }

    static void main(String[] args) {
        Queue q = new Queue(3);
        q.add(1);
        q.add(2);
        q.add(3);
        System.out.println(q.remove());
        q.add(4);
        System.out.println(q.remove());
        q.add(5);

        while (!q.isEmpty()){
            System.out.println(q.peek());
            q.remove();
        }
    }
}
