package greedyAlgorithms;

import java.util.Arrays;
import java.util.Comparator;

public class FractionalKnapsack {

    public static int fractionalKnapsack(int[] value, int[] weight, int maxWeight){
        // First calculate the ratio to make sure we choose the less weight and big value
        double[][] ratio = new double[value.length][2];
        for (int i = 0; i < value.length; i++){
            ratio[i][0] = i;
            ratio[i][1] = value[i] / (double) weight[i];
        }

        // sorting ascending order
        Arrays.sort(ratio, Comparator.comparingDouble(o->o[1]));

        // Calculate the finalValue with descending order to make sure we choose big ratio of the value
        int finalValue = 0;
        for (int i = ratio.length - 1; i >= 0; i--){
            int idx =(int) ratio[i][0];
            if(maxWeight >= weight[idx]){
                // Here we add full of the weight because here is the best ratio of the value and we have pace to the knapsack.
                maxWeight -= weight[idx];
                finalValue += value[idx];
            }else {
                // This is the parts of the weight not full of weight is able to keep in the knapsack
                // Calculation is simple just multiply the existing weight to the ratio
                finalValue += (int)(ratio[i][1] * maxWeight);
                maxWeight = 0;
                break;
            }
        }
        return finalValue;
    }

    static void main(String[] args) {
        int[] value = {120,100,60};
        int[] weight = {30,20,10};
        int maxWeight = 50;
        System.out.println(fractionalKnapsack(value,weight,maxWeight));
    }
}
