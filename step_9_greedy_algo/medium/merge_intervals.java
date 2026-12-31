package step_9_greedy_algo.medium;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class merge_intervals {
    public List<List<Integer>> merge(List<List<Integer>> intervals) {
        List<List<Integer>> list = new ArrayList<>();

        int i = 0;
        while (i < intervals.size()) {
            int start = intervals.get(i).get(0);
            int end = intervals.get(i).get(1);

            while (i + 1 < intervals.size() && end >= intervals.get(i + 1).get(0)) {
                end = Math.max(end, intervals.get(i + 1).get(1));
                i++;
            }
            list.add(Arrays.asList(start, end));
            i++;
        }
        return list;
    }

    public static void main(String[] args) {

        merge_intervals obj = new merge_intervals();

        List<List<Integer>> intervals = new ArrayList<>();

        intervals.add(Arrays.asList(1, 3));
        intervals.add(Arrays.asList(2, 6));
        intervals.add(Arrays.asList(8, 10));
        intervals.add(Arrays.asList(9, 11));

        List<List<Integer>> ans = obj.merge(intervals);

        System.out.println(ans);
    }
}
