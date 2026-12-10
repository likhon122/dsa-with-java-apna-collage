package stack.part2;

import java.util.Stack;

public class DuplicateParentheses {

    private static char matchingOpen(char closeBracket) {
        if (closeBracket == ')') return '(';
        if (closeBracket == '}') return '{';
        return '[';
    }

    static boolean duplicateParentheses(String str){
        Stack<Character> stack = new Stack<>();

        for (int i = 0; i < str.length(); i++){
            char currentChar = str.charAt(i);

            if(currentChar == ')' || currentChar == '}' || currentChar == ']'){
                char expectedOpen = matchingOpen(currentChar);
                if(expectedOpen == stack.peek()){
                    return true;
                }
                while (stack.peek() != expectedOpen){
                    System.out.println(stack +" " +  i);
                    stack.pop();
                }
                stack.pop();
            }else {
                System.out.println(currentChar);
                stack.push(currentChar);
            }
        }
        System.out.println(stack);
        return false;
    }

    static void main(String[] args) {
        System.out.println(duplicateParentheses("(((a+b)+(b+c)))"));
    }
}
