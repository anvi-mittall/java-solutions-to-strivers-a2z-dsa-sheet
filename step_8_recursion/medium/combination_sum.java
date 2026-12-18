package step_8_recursion.medium;

import java.util.ArrayList;
import java.util.List;

public class combination_sum {
    List<List<Integer>> ans = new ArrayList<>();

    public List<List<Integer>> combinationSum(int[] candidates, int target) {

        findCombination(0, 0, target, new ArrayList<>(), candidates);
        return ans;
    }

    public void findCombination(int index, int sum, int target, List<Integer> list, int[] candidates) {
        if (sum == target) {
            ans.add(new ArrayList<>(list));
            return;
        }

        if (index == candidates.length || sum > target) {
            return;
        }

        list.add(candidates[index]);
        findCombination(index, sum + candidates[index], target, list, candidates);

        list.remove(list.size() - 1);
        findCombination(index + 1, sum, target, list, candidates);
    }

    public static void main(String[] args) {
        combination_sum obj = new combination_sum();
        int[] candidates = {2, 3, 6, 7};
        int target = 7;
        List<List<Integer>> result = obj.combinationSum(candidates, target);
        System.out.println("The combinations that sum up to " + target + " are: " + result);
    }
}
