package step_9_greedy_algo.medium;

import java.util.Arrays;

public class non_overlapping_intervals {
    public int MaximumNonOverlappingIntervals(int[][] intervals) {
        Arrays.sort(intervals, (a, b) -> a[1] - b[1]);

        int end = intervals[0][1];
        int count = 0;

        for (int i = 1; i < intervals.length; i++) {
            if (intervals[i][0] >= end) {
                end = intervals[i][1];
            } else {
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        non_overlapping_intervals obj = new non_overlapping_intervals();

        int[][] intervals = {
                { 1, 2 },
                { 2, 3 },
                { 3, 4 },
                { 1, 3 }
        };

        int ans = obj.MaximumNonOverlappingIntervals(intervals);

        System.out.println(ans);
    }
}
