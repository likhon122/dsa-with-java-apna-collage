package stack;

import java.util.Stack;

public class ReverseString {

    public static String reverseString(String str){
        Stack<Character> stack = new Stack<>();
        int i = 0;
        while ( i < str.length()){
            stack.push(str.charAt(i));
            i++;
        }

        StringBuilder result = new StringBuilder();

        while (!stack.isEmpty()){
            result.append(stack.pop());
        }
        return  result.toString();
    }

    static void main(String[] args) {
        System.out.println(reverseString("abc"));
    }
}
