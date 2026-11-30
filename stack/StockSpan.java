package stack;

import java.util.Stack;

public class StockSpan {
    public static void stockSpan(int[] stocks, int[] span){
        Stack<Integer> s = new Stack<>();
        span[0] = 1;
        s.push(0);
        for (int i = 1; i < stocks.length; i++){
           int currentStock = stocks[i];

           while (!s.isEmpty() && currentStock >= stocks[s.peek()]){
               s.pop();
           }

           if(s.isEmpty()){
               span[i] = i + 1;
           }else {
               span[i] = i - s.peek();
           }

           s.push(i);
        }
    }

    static void main(String[] args) {
        int[] stock = {100, 80,60,70,60,85,100};
        int[] span = new int[stock.length];
        stockSpan(stock,span);

        for (int j : span) {
            System.out.println(j);
        }
    }
}