package step_9_greedy_algo.medium;

import java.util.Arrays;

public class job_sequencing_problem {
    public int[] JobScheduling(int[][] Jobs) {
        Arrays.sort(Jobs, (a, b) -> b[2] - a[2]);
        int maxdeadline = 0;

        for (int i = 0; i < Jobs.length; i++) {
            maxdeadline = Math.max(maxdeadline, Jobs[i][1]);
        }

        int[] slot = new int[maxdeadline + 1];
        Arrays.fill(slot, -1);

        int count = 0;
        int sum = 0;

        for (int i = 0; i < Jobs.length; i++) {
            int d = Jobs[i][1];
            for (int j = d; j >= 1; j--) {
                if (slot[j] == -1) {
                    slot[j] = Jobs[i][0];
                    count++;
                    sum += Jobs[i][2];
                    break;
                }
            }
        }
        return new int[] { count, sum };

    }

    public static void main(String[] args) {

        job_sequencing_problem obj = new job_sequencing_problem();

        int[][] Jobs = {
                { 1, 4, 20 },
                { 2, 1, 10 },
                { 3, 1, 40 },
                { 4, 1, 30 }
        };

        int[] ans = obj.JobScheduling(Jobs);

        System.out.println("Jobs completed: " + ans[0]);
        System.out.println("Maximum Profit: " + ans[1]);
    }
}
