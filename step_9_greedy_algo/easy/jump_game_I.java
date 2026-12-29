package step_9_greedy_algo.easy;

public class jump_game_I {
    public boolean canJump(int[] nums) {
        int max = 0;
        if (nums.length == 1) {
            return true;
        }
        for (int i = 0; i < nums.length - 1; i++) {
            if (i > max) {
                return false;
            }

            max = Math.max(max, i + nums[i]);

            if (max >= nums.length - 1) {
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        jump_game_I obj = new jump_game_I();

        int[] nums = { 2, 3, 1, 1, 4 };

        System.out.println(obj.canJump(nums));
    }
}
