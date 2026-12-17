package step_8_recursion.medium;

import java.util.ArrayList;
import java.util.List;

public class power_set {
    public List<List<Integer>> powerSet(int[] nums) {
        List<List<Integer>> outer = new ArrayList<>();
        outer.add(new ArrayList<>());

        for(int num : nums){
            int n = outer.size();
            for(int i=0; i<n; i++){
                List<Integer> internal = new ArrayList<>(outer.get(i));
                internal.add(num);
                outer.add(internal);
            }
        }
        return outer;
    }

    public static void main(String[] args) {
        power_set obj = new power_set();
        int[] nums = {1, 2, 3};
        List<List<Integer>> result = obj.powerSet(nums);
        System.out.println("The power set is: " + result);
    }
}
