package greedyAlgorithms;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;

public class ActivitySelection {

    static int activitySelectionIfSorted(int[] start, int[] end){
        if(start.length == 0){
            return 0;
        }

        // In question given that the last activity is already sorted so we pick the first activity as a first chosen activity
        ArrayList<Integer> activity = new ArrayList<>();
        activity.add(0);

        int count = 1;
        int lastChosenTime = end[0];
        // Then we find the non overlap activity
        for (int i =1; i < start.length; i++){
            // if start time >= lastChosen time activity then it's the right activity so count it
            if(start[i] >= lastChosenTime){
                activity.add(i);
                lastChosenTime = end[i];
                count++;
            }
        }

        for (Integer integer : activity) {
            System.out.print("A" + integer + " ");
        }
        System.out.println();
        return count;
    }

    static int activitySelection(int[] start, int[] end){
        if(start.length == 0){
            return 0;
        }
        // Sort the end time wise because we want to find overlap time.
        int[][] activities = new int[start.length][3];
        for (int i = 0; i < start.length; i++){
            activities[i][0] = i;
            activities[i][1] = start[i];
            activities[i][2] = end[i];
        }

        // Sort using lambda function
        Arrays.sort(activities, Comparator.comparingDouble(o -> o[2]));

        // We choose the first activity because we already sorted the last activity wise
        ArrayList<Integer> activity = new ArrayList<>();
        activity.add(0);
        int count = 1;
        int lastChosenTime = activities[0][2];
        // Then we find the non overlap activity
        for (int i =1; i < activities.length; i++){
            // if start time >= lastChosen time activity then it's the right activity so count it
            if(activities[i][1] >= lastChosenTime){
                activity.add(i);
                lastChosenTime = activities[i][2];
                count++;
            }
        }

        for (Integer integer : activity) {
            System.out.print("A" + activities[integer][0] + " ");
        }
        System.out.println();
        return count;
    }

    static void main(String[] args) {
//        int[] start = {1,3,0,5,8,5};
//        int[] end = {2,4,6,7,9,9};
//        System.out.println("Max Activity = " + activitySelectionIfSorted(start,end));
        int[] start = {0,1,3,5,5,8};
        int[] end = {6,2,4,7,9,9};
        System.out.println("Max Activity = " + activitySelection(start,end));
    }
}
