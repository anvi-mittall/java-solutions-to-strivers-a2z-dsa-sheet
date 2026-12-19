package step_8_recursion.medium;

public class count_all_subsequences_with_sum_k {
    public int countSubsequenceWithTargetSum(int[] nums, int k) {
        return countSubsequences(0,0,nums,k);
    }

    public int countSubsequences(int index, int sum, int[] nums, int k){
        if(index == nums.length){
            if(sum == k){
                return 1;
            }
            return 0;
        }

        int pick = countSubsequences(index + 1, sum + nums[index], nums, k);

        int nonpick = countSubsequences(index + 1, sum, nums, k);

        return pick + nonpick;
    }

    public static void main(String[] args) {
        count_all_subsequences_with_sum_k obj = new count_all_subsequences_with_sum_k();
        int[] nums = {1, 2, 3, 4, 5};
        int k = 5;
        int result = obj.countSubsequenceWithTargetSum(nums, k);
        System.out.println("The number of subsequences that sum up to " + k + " is: " + result);
    }
}
