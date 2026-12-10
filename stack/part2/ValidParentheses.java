package stack.part2;

import java.util.Stack;

public class ValidParentheses {


    static boolean validParentheses(String str){
        Stack<Character> stack = new Stack<>();

        for (int i = 0; i < str.length(); i++){
            char bracket = str.charAt(i);

            if(bracket == '(' || bracket == '{' || bracket == '[') {
                stack.push(bracket);
            }else {
                if(stack.isEmpty()) return false;

                char stackBracket = stack.peek();
                if(bracket == ')' && stackBracket != '(' || bracket == '}' && stackBracket != '{' || bracket == ']' && stackBracket != '['){
                    return false;
                }
                stack.pop();
            }
        }
        return stack.isEmpty();
    }


    static void main(String[] args) {
        String str = "({[]{}()})";
        System.out.println(validParentheses(str)); // true
        System.out.println(validParentheses("(((")); // false
        System.out.println(validParentheses("([)]")); // false
    }
}
