package stack.part2;
import java.util.Stack;

// Time complexity O(n) space complexity O(n)
public class MaxRectangularArea {

    static int maxRectangularArea(int[] heights){
        int maxArea = 0;
        int[] nsr = new int[heights.length];
        int[] nsl = new int[heights.length];
        Stack<Integer> stack = new Stack<>();

        // Calculate next smaller right O(n)
        for (int i = heights.length - 1; i >= 0; i--){
            while (!stack.isEmpty() && heights[i] <= heights[stack.peek()]){
                stack.pop();
            }
            if (stack.isEmpty()){
                nsr[i] = heights.length;
            }else {
                nsr[i] = stack.peek();
            }
            stack.push(i);
        }

        // Calculate next smaller left O(n)
        stack.clear();
        for (int i = 0; i < heights.length; i++){
            while (!stack.isEmpty() && heights[i] <= heights[stack.peek()]){
                stack.pop();
            }
            if(stack.isEmpty()){
                nsl[i] = -1;
            }else {
                nsl[i] = stack.peek();
            }
            stack.push(i);
        }

        // Calculate area O(n)
        for (int i = 0; i < heights.length; i++){
            int height = heights[i];
            int width = nsr[i] - nsl[i] - 1;
            int area = height * width;
            maxArea = Math.max(maxArea, area);
        }

        return maxArea;
    }

    static void main(String[] args) {
        int[] heights = {2,1,5,6,2,3};
        System.out.println(maxRectangularArea(heights));
    }
}
