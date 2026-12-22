package greedyAlgorithms;

import java.util.Arrays;
import java.util.Collections;

public class ChocolaProblem {
    public static int chocolaTotalCost(Integer[] costVer, Integer[] costHor){
        // At first check if the input is valid or not
        if(costHor.length == 0 && costVer.length == 0){
            System.out.println("Cuts are not possible because there is not chocolate!");
            return Integer.MIN_VALUE;
        }

        // Sort descending order cost vertical and cost horizontal because we cut bigger cost first because after single cut the pice of chocolate is increased!
        Arrays.sort(costVer, Collections.reverseOrder());
        Arrays.sort(costHor, Collections.reverseOrder());

        // We declare some pointers and tracking variable to iterate the two side of the chocolate and total cut cost and total cut in horizontal and vertical
        int v = 0;
        int h = 0;
        int horizontalCuts = 1, verticalCuts = 1;
        int totalCost = 0;

        // Cut if the vertical value is bigger, then cut vertical or cut horizontal
        while (costVer.length > v && costHor.length > h){
            if(costVer[v] >= costHor[h]){
                totalCost += (costVer[v] * horizontalCuts);
                verticalCuts++;
                v++;
            }else {
                totalCost += (costHor[h] * verticalCuts);
                horizontalCuts++;
                h++;
            }
        }

        // Cut existing if exist vertical or horizontal
        while (costVer.length > v){
            totalCost += (costVer[v] * horizontalCuts);
            verticalCuts++;
            v++;
        }

        while (costHor.length > h){
            totalCost += (costHor[h] * verticalCuts);
            horizontalCuts++;
            h++;
        }

        return totalCost;
    }
    static void main(String[] args) {
        int n = 4, m = 6;
        Integer[] costVertical = {2,1,3,1,4}; // m-1
        Integer[] costHorizontal = {4,1,2}; // n-1
        System.out.println("Total Cost = " + chocolaTotalCost(costVertical,costHorizontal));
    }
}
