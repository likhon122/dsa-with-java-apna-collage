package greedyAlgorithms;

import java.util.Arrays;
import java.util.Comparator;

public class MaxLengthChain {

    public static int maxLengthChain(int[][] pair){
        if(pair.length == 0){
            System.out.println("No chain possible");
            return Integer.MIN_VALUE;
        }
        // Sort the chain according to the last pair
        Arrays.sort(pair, Comparator.comparingDouble(o -> o[1]));

        // If last pair is less than the first pair then add it to the original length
        int chain = 1;
        int lastPair = pair[0][1];
        for (int i = 1; i < pair.length; i++){
            if(pair[i][0] >= lastPair){
                chain+=1;
                lastPair = pair[i][1];
            }
        }
        return chain;
    }

    static void main(String[] args) {
        int[][] pair = {{5,24},{39,60},{5,28},{27,40},{50,90}};
        System.out.println(maxLengthChain(pair));
    }
}
