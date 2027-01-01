package step_9_greedy_algo.medium;

import java.util.Arrays;

public class shortest_job_first {
    public long solve(int[] bt) {
        Arrays.sort(bt);

        long sum = 0;
        long avg = 0;

        for(int i=0; i<bt.length; i++){
            sum += bt[i-1];
            avg += sum;
        }
        return avg;
    }

    public static void main(String[] args) {
        shortest_job_first sjf = new shortest_job_first();
        int[] bt = {6, 8, 7, 3, 4};
        System.out.println(sjf.solve(bt));
    }
}
