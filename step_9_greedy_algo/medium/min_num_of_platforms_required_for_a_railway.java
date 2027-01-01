package step_9_greedy_algo.medium;

import java.util.Arrays;

public class min_num_of_platforms_required_for_a_railway {
    public int findPlatform(int[] arrival, int[] departure) {
        Arrays.sort(arrival);
        Arrays.sort(departure);

        int i = 0;
        int j = 0;
        int count = 0;
        int maxplatform = 0;

        while (i < arrival.length) {
            if (arrival[i] <= departure[j]) {
                count++;
                maxplatform = Math.max(count, maxplatform);
                i++;
            } else {
                count--;
                j++;
            }
        }
        return maxplatform;
    }

    public static void main(String[] args) {
        min_num_of_platforms_required_for_a_railway obj = new min_num_of_platforms_required_for_a_railway();
        int[] arrival = {900, 940, 950, 1100, 1500, 1800};
        int[] departure = {910, 1200, 1120, 1130, 1900, 2000};
        System.out.println(obj.findPlatform(arrival, departure));
    }
}
