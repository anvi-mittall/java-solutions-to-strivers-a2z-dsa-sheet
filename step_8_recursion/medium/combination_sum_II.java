package step_8_recursion.medium;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class combination_sum_II {
    List<List<Integer>> ans = new ArrayList<>();

    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);
        findCombination(0,0,target, new ArrayList<>(),candidates);
        return ans;
    }

    public void findCombination(int index, int sum, int target, List<Integer> list, int[] candidates){
        if(sum == target){
            ans.add(new ArrayList<>(list));
            return;
        }

        if(index == candidates.length || sum > target){
            return;
        }

        list.add(candidates[index]);
        findCombination(index + 1, sum + candidates[index], target, list, candidates);
        
        list.remove(list.size() - 1);

        int next = index + 1;
        while(next < candidates.length && candidates[next] == candidates[index]){
            next++;
        }
        findCombination(next, sum, target, list, candidates);
    }

    public static void main(String[] args) {
        combination_sum_II obj = new combination_sum_II();
        int[] candidates = {10,1,2,7,6,1,5};
        int target = 8;
        List<List<Integer>> result = obj.combinationSum2(candidates, target);
        System.out.println("The unique combinations that sum up to " + target + " are: " + result);
    }
}
