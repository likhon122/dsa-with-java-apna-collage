package greedyAlgorithms;

import java.util.ArrayList;

public class JobSequencing {
    static class Job{
        int deadline;
        int profit;
        int id;
        public Job(int deadline, int profit, int id){
            this.deadline = deadline;
            this.profit = profit;
            this.id = id;
        }
    }

    public static ArrayList<Integer> jobSequencing(int[][] jobInfo){
        // Make the arraylist of the objects of jobs
        ArrayList<Job> jobs = new ArrayList<>();
        for (int i = 0; i < jobInfo.length; i++){
            jobs.add(new Job(jobInfo[i][0], jobInfo[i][1],i));
        }

        // Sort the list of objects in descending order
        jobs.sort((a, b) -> b.profit - a.profit);

        // Now find the jobs by bigger profit of the time wise
        int time = 0;
        ArrayList<Integer> sequence = new ArrayList<>();

        for (Job currentJob : jobs) {
            if (currentJob.deadline > time) {
                sequence.add(currentJob.id);
                time++;
            }
        }
        return sequence;
    }

    public static void main(String[] args) {
        int[][] jobInfo = {{4,20},{1,10},{1,40},{1,30}};
        ArrayList<Integer> jobSequences = jobSequencing(jobInfo);
        for (Integer jobSequence : jobSequences) {
            System.out.print(jobSequence + " ");
        }
        System.out.println("Total Job sequences = " + jobSequences.size());
    }
}
