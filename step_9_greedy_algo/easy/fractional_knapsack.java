package step_9_greedy_algo.easy;

import java.util.Arrays;

public class fractional_knapsack {
    public double fractionalKnapsack(int[] val, int[] wt, long cap) {
        int n = wt.length;
        double[][] cal = new double[n][2];
        for (int i = 0; i < n; i++) {
            cal[i][0] = wt[i];
            cal[i][1] = (double) val[i] / wt[i];
        }

        Arrays.sort(cal, (a, b) -> Double.compare(b[1], a[1]));
        int sum = 0;

        for (int i = 0; i < n; i++) {
            if (wt[i] <= cap) {
                sum += cal[i][0] * cal[i][1];
                cap -= cal[i][0];
            } else {
                sum += cap * cal[i][1];
                break;
            }
        }
        return sum;
    }

    public static void main(String[] args) {
        fractional_knapsack obj = new fractional_knapsack();

        int[] val = { 60, 100, 120 };
        int[] wt = { 10, 20, 30 };

        System.out.println(obj.fractionalKnapsack(val, wt, 50));
    }
}
