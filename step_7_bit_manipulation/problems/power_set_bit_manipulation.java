package step_7_bit_manipulation.problems;

import java.util.ArrayList;
import java.util.List;

public class power_set_bit_manipulation {
    public List<List<Integer>> powerSet(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        int n = nums.length;

        for(int i=0; i<(1 << n); i++){
            List<Integer> list = new ArrayList<>();

            for(int j=0; j<n; j++){
                if((i & (1 << j)) != 0){
                    list.add(nums[j]);
                }
            }
            ans.add(list);
        }
        return ans;
    }

    public static void main(String[] args) {
        power_set_bit_manipulation obj = new power_set_bit_manipulation();
        int[] nums = {1, 2, 3};
        List<List<Integer>> result = obj.powerSet(nums);
        System.out.println("The power set is: " + result);
    }
}
