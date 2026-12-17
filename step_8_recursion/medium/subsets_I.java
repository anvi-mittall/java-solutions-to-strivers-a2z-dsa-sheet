package step_8_recursion.medium;

import java.util.ArrayList;
import java.util.List;

public class subsets_I {
    public List<Integer> subsetSums(int[] nums) {
        List<Integer> ans = new ArrayList<>();
        find(0,0,nums,ans);
        return ans;
    }

    static void find(int index, int sum, int[] nums, List<Integer> ans){
        if(index == nums.length){
            ans.add(sum);
            return;
        }

        find(index + 1, sum + nums[index], nums, ans);
        find(index + 1, sum, nums, ans);
    }

    public static void main(String[] args) {
        subsets_I obj = new subsets_I();
        int[] nums = {1, 2, 3};
        List<Integer> result = obj.subsetSums(nums);
        System.out.println("The subset sums are: " + result);
    }
}
