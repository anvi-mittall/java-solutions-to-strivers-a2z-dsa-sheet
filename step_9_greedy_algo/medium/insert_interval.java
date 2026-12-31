package step_9_greedy_algo.medium;

import java.util.ArrayList;
import java.util.List;

public class insert_interval {
    public int[][] insertNewInterval(int[][] Intervals, int[] newInterval) {
        List<int[]> list = new ArrayList<>();
        int i = 0;

        // Step 1: Add intervals before newInterval
        while (i < Intervals.length && Intervals[i][1] < newInterval[0]) {
            list.add(Intervals[i]);
            i++;
        }

        // Step 2: Merge overlapping intervals
        while (i < Intervals.length && Intervals[i][0] <= newInterval[1]) {
            newInterval[0] = Math.min(newInterval[0], Intervals[i][0]);
            newInterval[1] = Math.max(newInterval[1], Intervals[i][1]);

            i++;
        }
        list.add(newInterval);

        // Step 3: Add remaining intervals
        while (i < Intervals.length) {
            list.add(Intervals[i]);
            i++;
        }

        return list.toArray(new int[list.size()][]);
    }

    public static void main(String[] args) {

        insert_interval obj = new insert_interval();

        int[][] Intervals = {
                { 1, 3 },
                { 6, 9 }
        };

        int[] newInterval = { 2, 5 };

        int[][] ans = obj.insertNewInterval(Intervals, newInterval);

        for (int i = 0; i < ans.length; i++) {
            System.out.println("[" + ans[i][0] + ", " + ans[i][1] + "]");
        }
    }
}
