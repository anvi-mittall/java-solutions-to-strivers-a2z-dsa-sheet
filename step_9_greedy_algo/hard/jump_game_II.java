package step_9_greedy_algo.hard;

public class jump_game_II {
    int jump(int[] nums) {
        int max = 0;
        int count = 0;
        int end = 0;

        for(int i=0; i<nums.length-1; i++){
            max = Math.max(max, i+nums[i]);

            if(i == end){
                count++;
                end = max;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        jump_game_II obj = new jump_game_II();
        int[] nums = {2,3,1,1,4};
        System.out.println(obj.jump(nums));
    }
}
