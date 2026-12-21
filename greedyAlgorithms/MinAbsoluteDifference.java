package greedyAlgorithms;

import java.util.Arrays;

public class MinAbsoluteDifference {
    public static int minAbsoluteDifference(int[] A, int[] B){
        // Sort 2 arrays because of the min absolute of the pairs is small value - small value and big value - big value so we sort it
        Arrays.sort(A);
        Arrays.sort(B);

        // now calculate the min absolute
        int minAbs = 0;
        for(int i = 0; i < A.length; i++){
            minAbs += Math.abs(A[i] - B[i]);
        }

        return minAbs;
    }

    static void main(String[] args) {
        int[] A = {1,2,3};
        int[] B = {2,1,3};
        System.out.println("Minimum absolute is " + minAbsoluteDifference(A,B));
    }
}
