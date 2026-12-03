package stack;

import java.util.Arrays;
import java.util.Stack;

public class NextGreaterElement {


    public static void nextGreater(int[] arr){
        Stack<Integer> stack = new Stack<>();
        for (int i = arr.length-1; i >= 0; i--){
            while (!stack.isEmpty() && arr[i] >= stack.peek()){
                stack.pop();
            }
            int temp = arr[i];
            if(stack.isEmpty()){
                arr[i] = -1;
            }else {
                arr[i] = stack.peek();
            }
            stack.push(temp);
        }

    }
    static void main(String[] args) {
        int[] arr = {6,8,0,1,3};
        nextGreater(arr);
        System.out.println(Arrays.toString(arr));
    }
}
