package stack;

import java.util.Stack;

public class ReverseStack {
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

    public static void reverseStack(Stack<Integer> stack){
        // base case
        if(stack.isEmpty()){
            return;
        }

        int popValue = stack.pop();

        reverseStack(stack);

        pushLast(stack,popValue);
    }

    static void main(String[] args) {
        Stack<Integer> stack = new Stack<>();

        stack.push(3);
        stack.push(2);
        stack.push(1);

        System.out.println(stack);

        reverseStack(stack);
        System.out.println(stack);
    }
}
