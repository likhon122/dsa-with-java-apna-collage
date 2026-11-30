package stack;

import java.util.Stack;

// Time complexity O(n) Space complexity O(n)
public class PushLast {
    static void pushLast(Stack<Integer> stack, int value){
        // Base case and insertion case
        if(stack.isEmpty()){
            stack.push(value);
            return;
        }

        // store the pop value
        int popValue = stack.pop();

        // Recursively pop the value
        pushLast(stack,value);
        // Recursively push the pop value again
        stack.push(popValue);
    }

    static void main(String[] args) {
        Stack<Integer> stack = new Stack<>();

        stack.push(1);
        stack.push(2);
        stack.push(3);

        pushLast(stack,4);
        while (!stack.empty()){
            System.out.println(stack.peek());
            stack.pop();
        }
    }
}
