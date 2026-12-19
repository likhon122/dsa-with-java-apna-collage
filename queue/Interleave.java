package queue;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;

// Time and space complexity O(n)
public class Interleave {
    static void interleave(Queue<Integer> q){
        Queue<Integer> firstHalf = new LinkedList<>();
        int size = q.size();

        for (int i = 0; i < size/2; i++){
            firstHalf.add(q.remove());
        }

        while (!firstHalf.isEmpty()){
            q.add(firstHalf.remove());
            q.add(q.remove());
        }
    }

    static void main(String[] args) {
        Queue<Integer> q = new LinkedList<>(Arrays.asList(1,2,3,4,5,6,7,8,9,10));
        interleave(q);
        while (!q.isEmpty()){
            System.out.print(q.remove() + " ");
        }
    }
}
