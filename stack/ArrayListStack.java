package stack;

import java.util.ArrayList;

public class ArrayListStack {

    static class Stack{
        ArrayList<Integer> list = new ArrayList<>();

        // Is Empty stack
        public boolean isEmpty(){
            return list.isEmpty();
        }

        // Push
        public void push(int value){
            list.add(value);
        }

        // Pop
        public int pop(){
            if(isEmpty()) return -1;

            int popValue = list.getLast();
            list.removeLast();
            return popValue;
        }

        // Peek
        public int peek(){
            if(isEmpty()) return -1;

            return list.getLast();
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
