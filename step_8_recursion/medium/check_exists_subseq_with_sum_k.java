package step_8_recursion.medium;

public class check_exists_subseq_with_sum_k {
    public boolean checkSubsequenceSum(int[] nums, int k) {
         return check(0,0, nums, k);
    }

    public boolean check(int index, int sum, int[] nums, int k){
        if(index == nums.length){
            if(sum == k){
                return true;
            }
            return false;
        }

        boolean pick = check(index + 1, sum + nums[index], nums, k);
        boolean notpick = check(index + 1, sum, nums, k);

        return pick || notpick;
    }

    public static void main(String[] args) {
        check_exists_subseq_with_sum_k obj = new check_exists_subseq_with_sum_k();
        int[] nums = {1, 2, 3, 4, 5};
        int k = 9;
        boolean result = obj.checkSubsequenceSum(nums, k);
        System.out.println("Does a subsequence exist that sums up to " + k + "? " + result);
    }
}
