package step_9_greedy_algo.medium;

import java.util.ArrayList;
import java.util.List;

public class insert_interval {
    public int[][] insertNewInterval(int[][] Intervals, int[] newInterval) {
        List<int[]> list = new ArrayList<>();
        int i = 0;
        
        // Step 1: Add intervals before newInterval
        while(i < Intervals.length && Intervals[i][1] < newInterval[0]){
            list.add(Intervals[i]);
            i++;
        }

        // Step 2: Merge overlapping intervals
        while(i < Intervals.length && Intervals[i][0] <= newInterval[1]){
            newInterval[0] = Math.min(newInterval[0], Intervals[i][0]);
            newInterval[1] = Math.max(newInterval[1], Intervals[i][1]);

            i++;
        }
        list.add(newInterval);

        // Step 3: Add remaining intervals
        while(i < Intervals.length){
            list.add(Intervals[i]);
            i++;
        }

        return list.toArray(new int[list.size()][]);
    }
}
