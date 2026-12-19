package queue;

public class QueueUsingArray {

    static class Queue{
        static int[] arr;
        static int size;
        static int rear = -1;

        public Queue(int size){
            arr = new int[size];
            size = -1;
        }

        // isEmpty
        public boolean isEmpty(){
            return rear == -1;
        }

        // Add
        public void add(int value){
            if(arr.length -1 == rear){
                System.out.println("Queue is full.");
                return;
            }
            rear += 1;
            arr[rear] = value;
        }

        // Remove
        public int remove(){
            if(isEmpty()){
                System.out.println("Queue is empty.");
                return Integer.MIN_VALUE;
            }
            int front = arr[0];
            for (int i = 0; i<rear; i++){
                arr[i] = arr[i+1];
            }
            rear -= 1;
            return front;
        }

        // Peek
        public int peek(){
            if(isEmpty()){
                System.out.println("Queue is empty.");
                return Integer.MIN_VALUE;
            }
            return arr[0];
        }
    }

    static void main(String[] args) {
        Queue q = new Queue(3);
        q.add(1);
        q.add(2);
        q.add(3);

        while (!q.isEmpty()){
            System.out.println(q.peek());
            q.remove();
        }
    }
}
