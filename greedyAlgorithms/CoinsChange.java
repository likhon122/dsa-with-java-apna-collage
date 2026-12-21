package greedyAlgorithms;

import java.util.Arrays;
import java.util.Collections;

public class CoinsChange {

    // Time complexity O(NlogN + A) space O(logN)
    public static int coins(int[] denomination, int amount){
        // Sort the denomination by ascending order
        Arrays.sort(denomination);

        int count = 0;
        // We sort ascending order, but we need the bigger value of the note so we travel the last of the array
        for (int i = denomination.length - 1; i >= 0; i--){
            // Check if amount is grater then the current denomination then we give that note
            if(amount >= denomination[i]){
                while (amount >= denomination[i]){
                    count += 1;
                    amount -= denomination[i];
                    System.out.print(denomination[i] + " ");
                }
            }
        }
        System.out.println();
        return count;
    }

    // Time complexity O(NlogN) space O(logN)
    public static int coinsChange(int[] denomination, int amount) {
            // Edge-case guard: nothing to process if the array is missing/empty
            if (denomination == null || denomination.length == 0 || amount <= 0) {
                return 0;
            }

            // Sort denominations in ascending order so we can walk backward
            Arrays.sort(denomination);

            int count = 0;
            StringBuilder usedCoins = new StringBuilder(); // Buffers output for cleaner, faster printing

            // Loop from largest denomination to smallest.
            for (int i = denomination.length - 1; i >= 0 && amount > 0; i--) {
                int coin = denomination[i];
                if(coin > amount || coin <= 0){
                    continue;
                }

                int num = amount / coin;
                amount %= coin;
                count += num;

//                for (int k = 0; k < num; k++){
//                    usedCoins.append(coin).append(' ');
//                }
                usedCoins.append(coin).append(" x ").append(num).append(", ");
            }

            // Print the sequence of coins/notes used (trim removes the trailing space)
            System.out.println(usedCoins.toString().trim());
            return count;
        }

    static void main(String[] args) {
        int[] denomination = {1,2,5,10,20,50,100,200,500,1000};
//        System.out.println(coins(denomination,20091));
        System.out.println(coinsChange(denomination,591));
    }

}
